package com.colegio.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;
import java.io.InputStream;

public class ConnectionManager {
    private static String url;
    private static String user;
    private static String password;

    static {
        try (InputStream in = ConnectionManager.class.getClassLoader().getResourceAsStream("db.properties")) {
            Properties props = new Properties();
            props.load(in);
            url = props.getProperty("db.url");
            user = props.getProperty("db.user");
            password = props.getProperty("db.password");
        } catch (Exception e) {
            e.printStackTrace();
            // Defaults (assumptions)
            url = "jdbc:mysql://127.0.0.1:3306/colegio?serverTimezone=UTC";
            user = "root";
            password = "";
        }
    }

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(url, user, password);
    }
}
