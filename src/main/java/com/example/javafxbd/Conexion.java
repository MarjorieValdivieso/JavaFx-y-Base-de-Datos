package com.example.javafxbd;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    public static Connection getConexion() throws SQLException {

        String URL = "jdbc:postgresql://localhost:5432/Tienda";
        String USER = "postgres";
        String PASSWORD = "12345";

        try {

            Class.forName("org.postgresql.Driver");

            return DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver de PostgreSQL no encontrado: " + e.getMessage());
        }
    }
}