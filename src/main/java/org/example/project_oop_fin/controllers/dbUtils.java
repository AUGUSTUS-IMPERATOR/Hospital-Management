package org.example.project_oop_fin.controllers;

import java.sql.*;

public class dbUtils {
    private static final String URL = "jdbc:postgresql://localhost:5432/gestionhospitalisation";
    private static final String USER = "postgres";
    private static final String PASSWORD = "123";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
