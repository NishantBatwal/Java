
package com.academy;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    // INSERT STUDENT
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

            int rows = ps.executeUpdate();

            return rows > 0;
        }
    }

    // DISPLAY ALL STUDENTS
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
}
