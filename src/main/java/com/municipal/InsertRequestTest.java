package com.municipal;

import com.municipal.dao.ServiceRequestDAO;
import com.municipal.model.ServiceRequest;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class InsertRequestTest implements CommandLineRunner {

    private final ServiceRequestDAO requestDAO;

    public InsertRequestTest(ServiceRequestDAO requestDAO) {
        this.requestDAO = requestDAO;
    }

    @Override
    public void run(String... args) {

        System.out.println("\n===== MUNICIPAL SERVICE REQUESTS =====");

        for (ServiceRequest request
                : requestDAO.getAllServiceRequests()) {

            System.out.println("Request ID: " + request.getRequestId());
            System.out.println("Citizen: " + request.getCitizenName());
            System.out.println("Email: " + request.getEmail());
            System.out.println("Service: " + request.getServiceType());
            System.out.println("Description: " + request.getDescription());
            System.out.println("Address: " + request.getAddress());
            System.out.println("Status: " + request.getStatus());

            System.out.println("--------------------------------");
        }
    }
}
