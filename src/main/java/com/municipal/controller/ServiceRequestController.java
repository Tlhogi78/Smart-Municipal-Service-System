package com.municipal.controller;

import com.municipal.model.ServiceRequest;
import com.municipal.service.ServiceRequestService;
import java.util.List;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/requests")
public class ServiceRequestController {

    private final ServiceRequestService requestService;

    // Constructor-based dependency injection
    public ServiceRequestController(
            ServiceRequestService requestService) {

        this.requestService = requestService;
    }

    // POST endpoint: Add a service request
    @PostMapping
    public ResponseEntity<?> addServiceRequest(
            @RequestBody ServiceRequest request) {

        try {

            if (request.getCitizenName() == null
                    || request.getCitizenName().trim().isEmpty()
                    || request.getEmail() == null
                    || request.getEmail().trim().isEmpty()
                    || request.getServiceType() == null
                    || request.getServiceType().trim().isEmpty()
                    || request.getDescription() == null
                    || request.getDescription().trim().isEmpty()
                    || request.getAddress() == null
                    || request.getAddress().trim().isEmpty()) {

                throw new IllegalArgumentException(
                        "All required fields must be completed.");
            }

            ServiceRequest savedRequest
                    = requestService.addServiceRequest(request);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(savedRequest);

        } catch (IllegalArgumentException e) {

            return ResponseEntity.badRequest().body(
                    "Invalid request: " + e.getMessage());

        } catch (Exception e) {

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Unable to process service request.");
        }
    }
    // GET endpoint: Retrieve all service requests
    @GetMapping
    public List<ServiceRequest> getAllServiceRequests() {

        return requestService.getAllServiceRequests();
    }
}
