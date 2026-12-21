package com.municipal;

import com.municipal.dao.DBConnection;
import java.sql.Connection;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ConnectionTest implements CommandLineRunner {

    private final DBConnection dbConnection;

    public ConnectionTest(DBConnection dbConnection) {
        this.dbConnection = dbConnection;
    }

    @Override
    public void run(String... args) {

        try (Connection connection = dbConnection.getConnection()) {

            if (connection != null) {
                System.out.println("JDBC TEST SUCCESSFUL!");
            }

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
}
