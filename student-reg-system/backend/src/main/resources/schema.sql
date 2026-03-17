-- ══════════════════════════════════════════════════════
--  Student Course Registration System  ·  schema.sql
--  Run once:  mysql -u root -p < schema.sql
-- ══════════════════════════════════════════════════════

CREATE DATABASE IF NOT EXISTS student_reg_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE student_reg_db;

-- ── Students ───────────────────────────────────────────
CREATE TABLE IF NOT EXISTS students (
  student_id   BIGINT        NOT NULL AUTO_INCREMENT,
  name         VARCHAR(100)  NOT NULL,
  email        VARCHAR(150)  NOT NULL,
  department   VARCHAR(100)  NOT NULL,
  created_at   TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at   TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP
                               ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (student_id),
  CONSTRAINT uq_student_email UNIQUE (email)
);

-- ── Courses ────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS courses (
  course_id    BIGINT        NOT NULL AUTO_INCREMENT,
  course_name  VARCHAR(150)  NOT NULL,
  trainer_name VARCHAR(100)  NOT NULL,
  created_at   TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at   TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP
                               ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (course_id)
);

-- ── Registrations ─────────────────────────────────────
CREATE TABLE IF NOT EXISTS registrations (
  registration_id   BIGINT  NOT NULL AUTO_INCREMENT,
  student_id        BIGINT  NOT NULL,
  course_id         BIGINT  NOT NULL,
  registration_date DATE    NOT NULL DEFAULT (CURRENT_DATE),
  PRIMARY KEY (registration_id),
  CONSTRAINT uq_student_course  UNIQUE (student_id, course_id),
  CONSTRAINT fk_reg_student     FOREIGN KEY (student_id)
    REFERENCES students(student_id) ON DELETE CASCADE,
  CONSTRAINT fk_reg_course      FOREIGN KEY (course_id)
    REFERENCES courses(course_id)  ON DELETE CASCADE
);

-- ── Sample Data ────────────────────────────────────────
INSERT IGNORE INTO students (name, email, department) VALUES
  ('Alice Johnson',  'alice@example.com',  'Computer Science'),
  ('Bob Smith',      'bob@example.com',    'Mechanical Engineering'),
  ('Carol Perez',    'carol@example.com',  'Electronics'),
  ('David Kumar',    'david@example.com',  'Information Technology');

INSERT IGNORE INTO courses (course_name, trainer_name) VALUES
  ('Java Full Stack Development',   'Mr. Rajan'),
  ('Data Structures & Algorithms',  'Ms. Priya'),
  ('Machine Learning Basics',       'Dr. Kumar'),
  ('Cloud & DevOps Fundamentals',   'Mr. Suresh');

INSERT IGNORE INTO registrations (student_id, course_id) VALUES
  (1, 1), (1, 2), (2, 1), (3, 3);
