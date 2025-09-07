package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
// import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Db {

    String url = "jdbc:mysql://localhost:3306/Contacts";
    String username = "root";
    String password = "Shiv@0912";

    Connection con = DriverManager.getConnection(url,username,password);

    public Db() throws SQLException {
    }

    public void close() throws SQLException {
        if (con != null && !con.isClosed()) {
            con.close();
            System.out.println("Database connection closed.");
        }
    }
}
