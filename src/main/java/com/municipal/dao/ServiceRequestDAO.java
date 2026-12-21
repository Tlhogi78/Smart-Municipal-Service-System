package com.municipal.dao;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.municipal.model.ServiceRequest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import org.springframework.stereotype.Repository;

@Repository
public class ServiceRequestDAO {

    private final DBConnection dbConnection;

    public ServiceRequestDAO(DBConnection dbConnection) {
        this.dbConnection = dbConnection;
    }

    public boolean addServiceRequest(ServiceRequest request) {

        String sql = "INSERT INTO service_requests "
                + "(citizen_name, email, service_type, description, address) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = dbConnection.getConnection(); PreparedStatement statement
                = connection.prepareStatement(sql)) {

            statement.setString(1, request.getCitizenName());
            statement.setString(2, request.getEmail());
            statement.setString(3, request.getServiceType());
            statement.setString(4, request.getDescription());
            statement.setString(5, request.getAddress());

            int rowsInserted = statement.executeUpdate();

            return rowsInserted > 0;

        } catch (SQLException e) {

            System.err.println("Error inserting service request: "
                    + e.getMessage());

            return false;
        }
    }
    public List<ServiceRequest> getAllServiceRequests() {

        List<ServiceRequest> requests = new ArrayList<>();

        String sql = "SELECT * FROM service_requests";

        try (Connection connection = dbConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql); ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                ServiceRequest request = new ServiceRequest(
                        resultSet.getInt("request_id"),
                        resultSet.getString("citizen_name"),
                        resultSet.getString("email"),
                        resultSet.getString("service_type"),
                        resultSet.getString("description"),
                        resultSet.getString("address"),
                        resultSet.getString("status")
                );

                requests.add(request);
            }

        } catch (SQLException e) {

            System.err.println("Error retrieving service requests: "
                    + e.getMessage());
        }

        return requests;
    }
}
