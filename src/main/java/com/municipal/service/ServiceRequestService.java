package com.municipal.service;

import com.municipal.dao.ServiceRequestRepository;
import com.municipal.model.ServiceRequest;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ServiceRequestService {

    private final ServiceRequestRepository requestRepository;

    // Constructor-based dependency injection
    public ServiceRequestService(
            ServiceRequestRepository requestRepository) {

        this.requestRepository = requestRepository;
    }

    // Add a new service request
    public ServiceRequest addServiceRequest(ServiceRequest request) {

        return requestRepository.save(request);
    }

    // Retrieve all service requests
    public List<ServiceRequest> getAllServiceRequests() {

        return requestRepository.findAll();
    }
}
