
package com.techforge.jdbc;

import java.sql.*;

public class StudentDAO {

    public void displayAll() {

        String sql = "SELECT stud_id, fullname, email, age, course, interested_subject FROM student ORDER BY stud_id";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.printf("%-8s %-22s %-28s %-5s %-18s %-20s%n",
                    "ID", "NAME", "EMAIL", "AGE", "COURSE", "INTERESTED_SUBJECT");

            while (rs.next()) {
                System.out.printf("%-8d %-22s %-28s %-5d %-18s %-20s%n",
                        rs.getInt("stud_id"),
                        rs.getString("fullname"),
                        rs.getString("email"),
                        rs.getInt("age"),
                        rs.getString("course"),
                        rs.getString("interested_subject"));
            }

        } catch (SQLException e) {
            error(e);
        }
    }

    public void add(int id, String name, String email, int age,
                    String course, String subject) {

        String sql = "INSERT INTO student(stud_id, fullname, email, age, course, interested_subject) VALUES(?,?,?,?,?,?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setInt(4, age);
            ps.setString(5, course);
            ps.setString(6, subject);

            System.out.println(ps.executeUpdate() + " student row(s) inserted.");

        } catch (SQLException e) {
            error(e);
        }
    }

    public void updateCourse(int id, String course) {

        String sql = "UPDATE student SET course=? WHERE stud_id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, course);
            ps.setInt(2, id);

            int n = ps.executeUpdate();

            System.out.println(n + " student row(s) updated.");

        } catch (SQLException e) {
            error(e);
        }
    }

    public void delete(int id) {

        String sql = "DELETE FROM student WHERE stud_id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);

            System.out.println(ps.executeUpdate() + " student row(s) deleted.");

        } catch (SQLException e) {
            error(e);
        }
    }

    // Display students whose course fees are greater than 5000
    public void displayStudentsByFees() {

        String sql = "SELECT student.stud_id, student.fullname, student.email, " +
                     "student.Course, courses.Fees " +
                     "FROM student " +
                     "INNER JOIN courses " +
                     "ON student.Course = courses.Course " +
                     "WHERE courses.Fees > ?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setBigDecimal(1, new java.math.BigDecimal("5000"));

            try (ResultSet rs = ps.executeQuery()) {

                System.out.printf("%-10s %-22s %-28s %-15s %-12s%n",
                        "ID", "NAME", "EMAIL", "COURSE", "FEES");

                // System.out.println("--------------------------------------------------------------------------");

                while (rs.next()) {
                    System.out.printf("%-10d %-22s %-28s %-15s %-12s%n",
                            rs.getInt("stud_id"),
                            rs.getString("fullname"),
                            rs.getString("email"),
                            rs.getString("Course"),
                            rs.getBigDecimal("Fees"));
                }
            }

        } catch (SQLException e) {
            error(e);
        }
    }

    static void error(SQLException e) {
        System.out.println("SQL error: " + e.getMessage());
    }
}
