
package com.student;

import java.sql.*;

public class StudentDao {

    // INSERT STUDENT
    public void insertStudent(String name, String department, double gpa) {
        String sql = "INSERT INTO students(name, department, gpa) VALUES(?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, department);
            ps.setDouble(3, gpa);

            ps.executeUpdate();
            System.out.println("Student Added Successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // VIEW ALL STUDENTS
    public void viewStudents() {
        String sql = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                    "ID: " + rs.getInt("id") +
                    " Name: " + rs.getString("name") +
                    " Department: " + rs.getString("department") +
                    " GPA: " + rs.getDouble("gpa")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // SEARCH STUDENT
    public void searchStudent(int id) {
        String sql = "SELECT * FROM students WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Department: " + rs.getString("department"));
                    System.out.println("GPA: " + rs.getDouble("gpa"));
                } else {
                    System.out.println("Student Not Found!");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // UPDATE STUDENT
    public void updateStudent(int id, String department, double gpa) {
        String sql = "UPDATE students SET department=?, gpa=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, department);
            ps.setDouble(2, gpa);
            ps.setInt(3, id);

            int rows = ps.executeUpdate();

            System.out.println(rows > 0 ?
                "Student Updated Successfully!" : "Student Not Found!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE STUDENT
    public void deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            System.out.println(rows > 0 ?
                "Student Deleted Successfully!" : "Student Not Found!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
