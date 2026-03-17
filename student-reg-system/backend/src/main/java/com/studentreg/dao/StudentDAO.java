package com.studentreg.dao;

import com.studentreg.exception.ResourceNotFoundException;
import com.studentreg.model.Student;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class StudentDAO {

    private static final Logger LOG = LoggerFactory.getLogger(StudentDAO.class);

    private final JdbcTemplate jdbc;

    public StudentDAO(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    /* ── RowMapper ─────────────────────────────────────── */
    private static final RowMapper<Student> MAPPER = (rs, n) -> {
        Student s = new Student();
        s.setStudentId(rs.getLong("student_id"));
        s.setName(rs.getString("name"));
        s.setEmail(rs.getString("email"));
        s.setDepartment(rs.getString("department"));
        if (rs.getTimestamp("created_at") != null)
            s.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        if (rs.getTimestamp("updated_at") != null)
            s.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        return s;
    };

    /* ── INSERT ─────────────────────────────────────────── */
    public Student save(Student s) {
        final String SQL =
            "INSERT INTO students (name, email, department) VALUES (?, ?, ?)";
        KeyHolder kh = new GeneratedKeyHolder();

        jdbc.update(con -> {
            PreparedStatement ps = con.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getDepartment());
            return ps;
        }, kh);

        long id = kh.getKey().longValue();
        LOG.debug("Inserted student id={}", id);
        return findById(id).orElseThrow();
    }

    /* ── SELECT ALL ──────────────────────────────────────── */
    public List<Student> findAll() {
        return jdbc.query(
            "SELECT * FROM students ORDER BY student_id", MAPPER);
    }

    /* ── SELECT BY ID ────────────────────────────────────── */
    public Optional<Student> findById(Long id) {
        List<Student> list = jdbc.query(
            "SELECT * FROM students WHERE student_id = ?", MAPPER, id);
        return list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
    }

    /* ── SELECT BY EMAIL ─────────────────────────────────── */
    public Optional<Student> findByEmail(String email) {
        List<Student> list = jdbc.query(
            "SELECT * FROM students WHERE email = ?", MAPPER, email);
        return list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
    }

    /* ── UPDATE ──────────────────────────────────────────── */
    public Student update(Long id, Student s) {
        requireExists(id);
        jdbc.update(
            "UPDATE students SET name=?, email=?, department=? WHERE student_id=?",
            s.getName(), s.getEmail(), s.getDepartment(), id);
        LOG.debug("Updated student id={}", id);
        return findById(id).orElseThrow();
    }

    /* ── DELETE ──────────────────────────────────────────── */
    public void delete(Long id) {
        requireExists(id);
        jdbc.update("DELETE FROM students WHERE student_id=?", id);
        LOG.debug("Deleted student id={}", id);
    }

    /* ── HELPERS ─────────────────────────────────────────── */
    public boolean existsByEmail(String email) {
        Integer c = jdbc.queryForObject(
            "SELECT COUNT(*) FROM students WHERE email=?", Integer.class, email);
        return c != null && c > 0;
    }

    public boolean existsByEmailExcludingId(String email, Long excludeId) {
        Integer c = jdbc.queryForObject(
            "SELECT COUNT(*) FROM students WHERE email=? AND student_id<>?",
            Integer.class, email, excludeId);
        return c != null && c > 0;
    }

    private void requireExists(Long id) {
        findById(id).orElseThrow(() ->
            new ResourceNotFoundException("Student not found with id: " + id));
    }
}
