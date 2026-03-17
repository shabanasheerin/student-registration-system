package com.studentreg.dao;

import com.studentreg.exception.ResourceNotFoundException;
import com.studentreg.model.Course;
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
public class CourseDAO {

    private static final Logger LOG = LoggerFactory.getLogger(CourseDAO.class);

    private final JdbcTemplate jdbc;

    public CourseDAO(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    /* ── RowMapper ─────────────────────────────────────── */
    private static final RowMapper<Course> MAPPER = (rs, n) -> {
        Course c = new Course();
        c.setCourseId(rs.getLong("course_id"));
        c.setCourseName(rs.getString("course_name"));
        c.setTrainerName(rs.getString("trainer_name"));
        if (rs.getTimestamp("created_at") != null)
            c.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        if (rs.getTimestamp("updated_at") != null)
            c.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        return c;
    };

    /* ── INSERT ─────────────────────────────────────────── */
    public Course save(Course c) {
        final String SQL =
            "INSERT INTO courses (course_name, trainer_name) VALUES (?, ?)";
        KeyHolder kh = new GeneratedKeyHolder();

        jdbc.update(con -> {
            PreparedStatement ps = con.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, c.getCourseName());
            ps.setString(2, c.getTrainerName());
            return ps;
        }, kh);

        long id = kh.getKey().longValue();
        LOG.debug("Inserted course id={}", id);
        return findById(id).orElseThrow();
    }

    /* ── SELECT ALL ──────────────────────────────────────── */
    public List<Course> findAll() {
        return jdbc.query(
            "SELECT * FROM courses ORDER BY course_id", MAPPER);
    }

    /* ── SELECT BY ID ────────────────────────────────────── */
    public Optional<Course> findById(Long id) {
        List<Course> list = jdbc.query(
            "SELECT * FROM courses WHERE course_id=?", MAPPER, id);
        return list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
    }

    /* ── UPDATE ──────────────────────────────────────────── */
    public Course update(Long id, Course c) {
        requireExists(id);
        jdbc.update(
            "UPDATE courses SET course_name=?, trainer_name=? WHERE course_id=?",
            c.getCourseName(), c.getTrainerName(), id);
        LOG.debug("Updated course id={}", id);
        return findById(id).orElseThrow();
    }

    /* ── DELETE ──────────────────────────────────────────── */
    public void delete(Long id) {
        requireExists(id);
        jdbc.update("DELETE FROM courses WHERE course_id=?", id);
        LOG.debug("Deleted course id={}", id);
    }

    /* ── HELPER ──────────────────────────────────────────── */
    private void requireExists(Long id) {
        findById(id).orElseThrow(() ->
            new ResourceNotFoundException("Course not found with id: " + id));
    }
}
