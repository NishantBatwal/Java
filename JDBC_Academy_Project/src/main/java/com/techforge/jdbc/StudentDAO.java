
package com.techforge.jdbc;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public void addStudent(Student s) throws SQLException {

        String query = "INSERT INTO student "
                + "(fullname, email, phone, age, course_id) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, s.getFullName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getPhone());
            ps.setInt(4, s.getAge());
            ps.setInt(5, s.getCourseId());

            ps.executeUpdate();

            System.out.println("Student added successfully!");
        }
    }

    public List<Student> getAllStudents() throws SQLException {

        List<Student> list = new ArrayList<>();

        String query = "SELECT stud_id, fullname, email, phone, age, course_id "
                + "FROM student";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Student s = new Student(
                    rs.getInt("stud_id"),
                    rs.getString("fullname"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getInt("age"),
                    rs.getInt("course_id")
                );

                list.add(s);
            }
        }

        return list;
    }

    public Student findById(int id) throws SQLException {

        String query = "SELECT * FROM student WHERE stud_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Student(
                        rs.getInt("stud_id"),
                        rs.getString("fullname"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getInt("age"),
                        rs.getInt("course_id")
                    );
                }
            }
        }

        return null;
    }

    public boolean updateStudent(Student s) throws SQLException {

        String query = "UPDATE student SET fullname=?, email=?, "
                + "phone=?, age=?, course_id=? WHERE stud_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, s.getFullName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getPhone());
            ps.setInt(4, s.getAge());
            ps.setInt(5, s.getCourseId());
            ps.setInt(6, s.getStudentId());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteStudent(int id) throws SQLException {

        String query = "DELETE FROM student WHERE stud_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }
}
