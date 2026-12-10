
package com.student;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {

    private static final String URL =
        "jdbc:sqlite:students.db";

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void createTable() {

        String sql = "CREATE TABLE IF NOT EXISTS students ("
                + "id INTEGER PRIMARY KEY, "
                + "name TEXT NOT NULL, "
                + "department TEXT NOT NULL, "
                + "gpa REAL NOT NULL)";

        try (Connection con = connect();
             Statement stmt = con.createStatement()) {

            stmt.execute(sql);
            System.out.println("Database connected successfully!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}

