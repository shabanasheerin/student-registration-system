package com.studentreg.dao;

import com.studentreg.exception.ResourceNotFoundException;
import com.studentreg.model.Registration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.List;
import java.util.Optional;

@Repository
public class RegistrationDAO {

    private static final Logger LOG = LoggerFactory.getLogger(RegistrationDAO.class);

    private final JdbcTemplate jdbc;

    public RegistrationDAO(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    /* ── RowMapper (works for plain + joined queries) ─── */
    private static final RowMapper<Registration> MAPPER = (rs, n) -> {
        Registration r = new Registration();
        r.setRegistrationId(rs.getLong("registration_id"));
        r.setStudentId(rs.getLong("student_id"));
        r.setCourseId(rs.getLong("course_id"));
        if (rs.getDate("registration_date") != null)
            r.setRegistrationDate(rs.getDate("registration_date").toLocalDate());
        // optional join columns — silently skipped if absent
        safeSet(rs, "student_name",       v -> r.setStudentName(v));
        safeSet(rs, "student_email",      v -> r.setStudentEmail(v));
        safeSet(rs, "student_department", v -> r.setStudentDepartment(v));
        safeSet(rs, "course_name",        v -> r.setCourseName(v));
        safeSet(rs, "trainer_name",       v -> r.setTrainerName(v));
        return r;
    };

    private static void safeSet(ResultSet rs, String col,
                                java.util.function.Consumer<String> setter) {
        try { setter.accept(rs.getString(col)); }
        catch (SQLException ignored) {}
    }

    /* ── base JOIN SQL ───────────────────────────────────── */
    private static final String JOIN_SQL = """
        SELECT r.registration_id, r.student_id, r.course_id, r.registration_date,
               s.name         AS student_name,
               s.email        AS student_email,
               s.department   AS student_department,
               c.course_name,
               c.trainer_name
        FROM   registrations r
        JOIN   students s ON s.student_id = r.student_id
        JOIN   courses  c ON c.course_id  = r.course_id
        """;

    /* ── INSERT ─────────────────────────────────────────── */
    public Registration register(Registration reg) {
        final String SQL =
            "INSERT INTO registrations (student_id, course_id, registration_date) VALUES (?,?,?)";
        KeyHolder kh = new GeneratedKeyHolder();

        jdbc.update(con -> {
            PreparedStatement ps = con.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS);
            ps.setLong(1, reg.getStudentId());
            ps.setLong(2, reg.getCourseId());
            ps.setDate(3, Date.valueOf(
                reg.getRegistrationDate() != null
                    ? reg.getRegistrationDate()
                    : java.time.LocalDate.now()));
            return ps;
        }, kh);

        long id = kh.getKey().longValue();
        LOG.debug("Created registration id={}", id);
        return findById(id).orElseThrow();
    }

    /* ── SELECT ALL ──────────────────────────────────────── */
    public List<Registration> findAll() {
        return jdbc.query(JOIN_SQL + " ORDER BY r.registration_id", MAPPER);
    }

    /* ── SELECT BY ID ────────────────────────────────────── */
    public Optional<Registration> findById(Long id) {
        List<Registration> list = jdbc.query(
            JOIN_SQL + " WHERE r.registration_id=?", MAPPER, id);
        return list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
    }

    /* ── SELECT BY STUDENT ───────────────────────────────── */
    public List<Registration> findByStudentId(Long studentId) {
        return jdbc.query(
            JOIN_SQL + " WHERE r.student_id=? ORDER BY r.registration_date DESC",
            MAPPER, studentId);
    }

    /* ── DUPLICATE CHECK ─────────────────────────────────── */
    public boolean alreadyRegistered(Long studentId, Long courseId) {
        Integer c = jdbc.queryForObject(
            "SELECT COUNT(*) FROM registrations WHERE student_id=? AND course_id=?",
            Integer.class, studentId, courseId);
        return c != null && c > 0;
    }

    /* ── DELETE ──────────────────────────────────────────── */
    public void delete(Long id) {
        findById(id).orElseThrow(() ->
            new ResourceNotFoundException("Registration not found with id: " + id));
        jdbc.update("DELETE FROM registrations WHERE registration_id=?", id);
        LOG.debug("Deleted registration id={}", id);
    }
}
