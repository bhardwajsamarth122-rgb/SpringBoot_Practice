package in.learning.springJDBC.repository;

import in.learning.springJDBC.dto.Student;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.List;

@Repository
public class StudentRepository {

    private final Logger log = LoggerFactory.getLogger(StudentRepository.class);

    private final JdbcTemplate jdbcTemplate;

    public StudentRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }



    // < ---------------------------------- CREATE STUDENT ---------------------------------- >

    public Student createStudent(Student student) throws SQLException {
        String query = """
                INSERT INTO students (name, email, age)
                VALUES (?, ?, ?)
                """;
        int rowAffected = jdbcTemplate.update(query,
                student.getName(), student.getEmail(), student.getAge()
        );
        if (rowAffected == 1) {

            log.info("Student Created successfully");

            Long idGenerated = jdbcTemplate.queryForObject(
                    "SELECT id FROM students WHERE email = ?",
                    Long.class,
                    student.getEmail()
            );

            if (idGenerated != null) {
                return getStudentById(idGenerated);
            }
        }

        return null;
    }


    // < ---------------------------------- XXXXXXXXXXXXXXXXX ---------------------------------- >


    // < ---------------------------------- UPDATE STUDENT ---------------------------------- >

    public Student updateStudent(Student student) throws SQLException {

        String query = """
            UPDATE students
            SET name = ? , age = COALESCE(?, age), email = ?
            WHERE id = ?
            """;

        int rowAffected = jdbcTemplate.update(
                query, student.getName(), student.getAge(), student.getEmail() , student.getId()
        );

        if (rowAffected == 1) {
            log.info("Student Updated successfully");
            return getStudentById(student.getId());
        }

        log.info("Student with id {} not found", student.getId());

        return null;
    }

    // < ---------------------------------- XXXXXXXXXXXXXXXXX ---------------------------------- >


    // < ---------------------------------- GET STUDENT ---------------------------------- >

    public Student getStudentById(long id) throws SQLException {

        String query = """
            SELECT id, name, email, age FROM students
            WHERE id = ?
            """;

        return jdbcTemplate.queryForObject(
                query,
                new StudentRowMapper(),
                id
        );
    }

    // < ---------------------------------- XXXXXXXXXXXXXXXXX ---------------------------------- >


    // < ---------------------------------- GET ALL STUDENT ---------------------------------- >

    public List<Student> getAllStudents()
            throws SQLException {

        String query = """
                SELECT * FROM students
                """;

        return jdbcTemplate.query(query, new StudentRowMapper());

    }

    // < ---------------------------------- XXXXXXXXXXXXXXXXX ---------------------------------- >


    // < ---------------------------------- DELETE STUDENT ---------------------------------- >

    public Boolean deleteStudentById(long id)
            throws SQLException {


        String query = """
                DELETE FROM students WHERE id = ?
                """;

        int rowAffected = jdbcTemplate.update(query, id);

            if (rowAffected == 1) {
                log.info("Student deleted successfully");
                return true;
            } else {
                log.info("Student deletion failed");
                return false;
            }

    }


    // < ---------------------------------- XXXXXXXXXXXXXXXXX ---------------------------------- >

}