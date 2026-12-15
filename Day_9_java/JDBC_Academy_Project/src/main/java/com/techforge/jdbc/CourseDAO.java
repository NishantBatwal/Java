
package com.techforge.jdbc;

import java.sql.*;
import java.math.BigDecimal;

public class CourseDAO {

    public void displayAll() {

    String sql = "SELECT c_id, Course, Duration, Fees, course_description, classname FROM courses ORDER BY c_id";

    try (Connection c = DBConnection.getConnection();
         PreparedStatement ps = c.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        System.out.printf("%-12s %-20s %-12s %-20s %-20s%n",
                "COURSE ID", "COURSE NAME", "FEES", "DESCRIPTION", "CLASS NAME");

        while (rs.next()) {
            System.out.printf("%-12d %-20s %-12s %-20s %-20s%n",
                    rs.getInt("c_id"),
                    rs.getString("Course"),
                    rs.getBigDecimal("Fees"),
                    rs.getString("course_description"),
                    rs.getString("classname"));
        }

    } catch (SQLException e) {
        StudentDAO.error(e);
    }
}

    

public void add(int id, String name, int duration, double fee,
                String description, String classname) {

    String sql = "INSERT INTO courses(c_id, Course, Duration, Fees, course_description, classname) VALUES(?,?,?,?,?,?)";

    try (Connection c = DBConnection.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setInt(3, duration);
        ps.setBigDecimal(4, BigDecimal.valueOf(fee));
        ps.setString(5, description);
        ps.setString(6, classname);

        System.out.println(ps.executeUpdate() + " course row(s) inserted.");

    } catch (SQLException e) {
        StudentDAO.error(e);
    }
}



    public void updateFee(int id, double fee) {

        String sql = "UPDATE courses SET Fees=? WHERE c_id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setBigDecimal(1, BigDecimal.valueOf(fee));
            ps.setInt(2, id);

            System.out.println(ps.executeUpdate() + " course row(s) updated.");

        } catch (SQLException e) {
            StudentDAO.error(e);
        }
    }

    public void delete(int id) {

        String sql = "DELETE FROM courses WHERE c_id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);

            System.out.println(ps.executeUpdate() + " course row(s) deleted.");

        } catch (SQLException e) {
            StudentDAO.error(e);
        }
    }
}
