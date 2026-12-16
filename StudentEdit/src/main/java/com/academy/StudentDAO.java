
package com.academy;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    // =====================================
    // INSERT STUDENT
    // =====================================

    public boolean insertStudent(String fullname,
                                 String email,
                                 int age,
                                 String course)
                                 throws SQLException {

        String query = "INSERT INTO student "
                + "(fullname, email, age, Course) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, fullname);
            ps.setString(2, email);
            ps.setInt(3, age);
            ps.setString(4, course);

            return ps.executeUpdate() > 0;
        }
    }

    // =====================================
    // DISPLAY ALL STUDENTS
    // =====================================

    public List<Student> getAllStudents() throws SQLException {

        List<Student> students = new ArrayList<>();

        String query = "SELECT stud_id, fullname, email, age, Course "
                + "FROM student ORDER BY stud_id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Student student = new Student(
                        rs.getInt("stud_id"),
                        rs.getString("fullname"),
                        rs.getString("email"),
                        rs.getInt("age"),
                        rs.getString("Course")
                );

                students.add(student);
            }
        }

        return students;
    }

    // =====================================
    // SEARCH STUDENTS BY NAME OR COURSE
    // =====================================

    public List<Student> searchStudents(String keyword)
            throws SQLException {

        List<Student> students = new ArrayList<>();

        String query = "SELECT stud_id, fullname, email, age, Course "
                + "FROM student "
                + "WHERE fullname LIKE ? ESCAPE '!' "
                + "OR Course LIKE ? ESCAPE '!' "
                + "ORDER BY stud_id DESC";

        String escapedKeyword = keyword
                .replace("!", "!!")
                .replace("%", "!%")
                .replace("_", "!_");

        String searchValue = "%" + escapedKeyword + "%";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, searchValue);
            ps.setString(2, searchValue);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Student student = new Student(
                            rs.getInt("stud_id"),
                            rs.getString("fullname"),
                            rs.getString("email"),
                            rs.getInt("age"),
                            rs.getString("Course")
                    );

                    students.add(student);
                }
            }
        }

        return students;
    }

    // =====================================
    // GET STUDENT BY ID
    // =====================================

    public Student getStudentById(int studId) throws SQLException {

        String query = "SELECT stud_id, fullname, email, age, Course "
                + "FROM student WHERE stud_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, studId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Student(
                            rs.getInt("stud_id"),
                            rs.getString("fullname"),
                            rs.getString("email"),
                            rs.getInt("age"),
                            rs.getString("Course")
                    );
                }
            }
        }

        return null;
    }

    // =====================================
    // UPDATE STUDENT
    // =====================================

    public boolean updateStudent(int studId,
                                 String fullname,
                                 String email,
                                 int age,
                                 String course)
                                 throws SQLException {

        String query = "UPDATE student SET "
                + "fullname = ?, email = ?, age = ?, Course = ? "
                + "WHERE stud_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, fullname);
            ps.setString(2, email);
            ps.setInt(3, age);
            ps.setString(4, course);
            ps.setInt(5, studId);

            return ps.executeUpdate() > 0;
        }
    }

    // =====================================
    // DELETE STUDENT
    // =====================================

    public boolean deleteStudent(int studId) throws SQLException {

        String query = "DELETE FROM student WHERE stud_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, studId);

            int rowsAffected = ps.executeUpdate();

            return rowsAffected > 0;
        }
    }
}
