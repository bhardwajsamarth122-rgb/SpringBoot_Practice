package in.samarth.repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import in.samarth.model.Student;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class StudentRepository {

    private final Logger log = LoggerFactory.getLogger(StudentRepository.class);
    String url = "jdbc:mysql://localhost:3306/student_crud_db";
    String user = "root";
    String password = "Sam@123!";

    // < ---------------------------------- CREATE STUDENT ---------------------------------- >

    public void createStudent(Student student) throws SQLException {

        log.info("................. Application has been Started .......................");

        Connection connection =
                DriverManager.getConnection(url, user, password);
        log.info("DataBase connection established");

        try {

            Statement statement = connection.createStatement();
            String query = """
                    INSERT INTO students (name, email, age)
                    VALUES (?, ?, ?)
                    """;

            PreparedStatement preparedStatement = getPrepared(student, connection, query);

            int res = preparedStatement.executeUpdate();
            if (res == 1) {
                log.info("Student Created successfully");
            } else {
                log.info("Student Creation failed");
            }
            connection.close();

        } catch (Exception e) {
            log.info("<---------- Connection Error ------------>");
            e.printStackTrace();
        } finally {
            connection.close();

        }

    }

    private PreparedStatement getPrepared
            (Student student, Connection connection, String query)
            throws SQLException {

        PreparedStatement prepared = connection.prepareStatement(query);
        prepared.setString(1, student.getName());
        prepared.setString(2, student.getEmail());
        prepared.setInt(3, student.getAge());
        return prepared;
    }

    // < ---------------------------------- XXXXXXXXXXXXXXXXX ---------------------------------- >


    // < ---------------------------------- UPDATE STUDENT ---------------------------------- >

    public void updateUser() {
        try {
            Connection connection =
                    DriverManager.getConnection(url, user, password);

            log.info("DataBase connection established");

            Statement statement = connection.createStatement();

            String query = """
                    UPDATE students set age = 223
                    where id = 2
                    """;

            int res = statement.executeUpdate(query);
            if (res == 1) {
                log.info("Student inserted successfully");
            } else {
                log.info("Student inserted failed");
            }
            connection.close();

        } catch (Exception e) {
            log.info("<---------- Connection Error ------------>");
            e.printStackTrace();
        }
    }

    // < ---------------------------------- XXXXXXXXXXXXXXXXX ---------------------------------- >


    // < ---------------------------------- GET STUDENT ---------------------------------- >

    public void getUserById(Student hemant) {

        try {
            Connection connection =
                    DriverManager.getConnection(url, user, password);

            log.info("DataBase connection established");

            Statement statement = connection.createStatement();

            String query = """
                    SELECT id, name, email, age From students
                    where id = 2
                    """;

            try (
                    // Object is type of ResultSet
                    ResultSet res = statement.executeQuery(query);
            ) {
                /* always think why I have put the .next
             thing before calling the mapRow */
                if (res.next()) {
                    Student student = mapRow(res);
                    System.out.println(student.toString());
                } else {
                    System.out.println("Student not found");
                }
            } finally {
                connection.close();
            }

        } catch (Exception e) {
            log.info("<---------- Connection Error ------------>");
            e.printStackTrace();
        }

    }

    private Student mapRow(ResultSet res) {
        Student student = new Student();
        try {

            student.setId(res.getLong("id"));
            student.setName(res.getString("name"));
            student.setEmail(res.getString("email"));
            student.setAge(res.getInt("age"));

        } catch (Exception e) {

        }

        return student;

    }

    // < ---------------------------------- XXXXXXXXXXXXXXXXX ---------------------------------- >


    // < ---------------------------------- GET ALL STUDENT ---------------------------------- >

    public void getAllStudents()
            throws SQLException {

        Connection connection = DriverManager.getConnection(url, user, password);
        String query = """
                Select * from students
                """;

        try (
                PreparedStatement preparedStatement = connection.prepareStatement(query);
                ResultSet res = preparedStatement.executeQuery();
        ) {

            List<Student> lst = getMappedList(res);

            if (lst.isEmpty()) {
                log.info("Student not found");
            } else {
                for (Student student : lst) {
                    System.out.println(student.toString());
                    System.out.println();
                    try {
                        Thread.sleep(1000);
                    } catch (Exception e) {
                    }
                }
            }

        } finally{
            connection.close();
        }

    }

    private List<Student> getMappedList(ResultSet res) throws SQLException {

        List<Student> lst = new ArrayList<>();

        while (res.next()) {
            Student student = new Student();
            student.setId(res.getLong("id"));
            student.setName(res.getString("name"));
            student.setEmail(res.getString("email"));
            student.setAge(res.getInt("age"));
            lst.add(student);
        }

        return lst;
    }

    // < ---------------------------------- XXXXXXXXXXXXXXXXX ---------------------------------- >


    // < ---------------------------------- CREATE STUDENT ---------------------------------- >

    public void deleteStudentById(int id)
            throws SQLException {

        Connection connection = DriverManager.getConnection(url, user, password);
        log.info("DataBase connection established");

        String query = """
                DELETE FROM students WHERE id = ?
                """;

        try (
                PreparedStatement preparedStatement = getPreparedForDeletion(id, connection, query)
        ) {
            int res = preparedStatement.executeUpdate();
            if (res == 1) {
                log.info("Student deleted successfully");
            } else {
                log.info("Student deletion failed");
            }
        } finally {
            connection.close();
        }
    }

    private PreparedStatement getPreparedForDeletion
            (int id, Connection connection, String query)
            throws SQLException {

        PreparedStatement preparedStatement = connection.prepareStatement(query);
        preparedStatement.setInt(1, id);
        return preparedStatement;
    }

    // < ---------------------------------- XXXXXXXXXXXXXXXXX ---------------------------------- >

}