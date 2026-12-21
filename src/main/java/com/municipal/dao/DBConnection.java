package com.municipal.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class DBConnection {

    @Value("${spring.datasource.url}")
    private String url;

    @Value("${spring.datasource.username}")
    private String username;

    @Value("${spring.datasource.password}")
    private String password;

    public Connection getConnection() {

        try {
            Connection connection = DriverManager.getConnection(
                    url, username, password);

            System.out.println("Database connected successfully!");

            return connection;

        } catch (SQLException e) {

            System.err.println("Database connection failed: "
                    + e.getMessage());

            return null;
        }
    }
}
