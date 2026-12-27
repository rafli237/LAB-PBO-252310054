package com.ibik.pbo.Pembelajaran;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {
    private static final String URL = "jdbc:postgresql://localhost:5432/pbo_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "isi_password_kamu";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}