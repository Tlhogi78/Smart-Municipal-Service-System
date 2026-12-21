package com.municipal.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;

@Entity
@Table(name = "service_requests")
public class ServiceRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "request_id")
    private int requestId;

    @Column(name = "citizen_name")
    private String citizenName;

    @Column(name = "email")
    private String email;

    @Column(name = "service_type")
    private String serviceType;

    @Column(name = "description")
    private String description;

    @Column(name = "address")
    private String address;

    @Column(name = "status")
    private String status = "Pending";

    // Required by JPA
    public ServiceRequest() {
    }

    // Constructor for creating new requests
    public ServiceRequest(String citizenName, String email,
            String serviceType, String description, String address) {

        this.citizenName = citizenName;
        this.email = email;
        this.serviceType = serviceType;
        this.description = description;
        this.address = address;
        this.status = "Pending";
    }

    // Constructor for retrieving existing requests
    public ServiceRequest(int requestId, String citizenName,
            String email, String serviceType, String description,
            String address, String status) {

        this.requestId = requestId;
        this.citizenName = citizenName;
        this.email = email;
        this.serviceType = serviceType;
        this.description = description;
        this.address = address;
        this.status = status;
    }

    public int getRequestId() {
        return requestId;
    }

    public String getCitizenName() {
        return citizenName;
    }

    public String getEmail() {
        return email;
    }

    public String getServiceType() {
        return serviceType;
    }

    public String getDescription() {
        return description;
    }

    public String getAddress() {
        return address;
    }

    public String getStatus() {
        return status;
    }
    public void setCitizenName(String citizenName) {
        this.citizenName = citizenName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

