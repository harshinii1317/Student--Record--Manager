
package com.student;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                "jdbc:sqlite:students.db"
            );
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }
}
