package com.crimemapper.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CitizenAlertRequest {
    
    @NotNull
    private Double latitude;
    
    @NotNull
    private Double longitude;
    
    @NotNull
    @Size(max = 100)
    private String alertType;
    
    @Size(max = 500)
    private String description;
    
    @NotNull
    private Integer severityLevel;
    
    @Size(max = 200)
    private String address;
    
    // Constructors
    public CitizenAlertRequest() {}
    
    public CitizenAlertRequest(Double latitude, Double longitude, String alertType, 
                              String description, Integer severityLevel, String address) {
        this.latitude = latitude;
        this.longitude = longitude;
        this.alertType = alertType;
        this.description = description;
        this.severityLevel = severityLevel;
        this.address = address;
    }
    
    // Getters and Setters
    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }
    
    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }
    
    public String getAlertType() { return alertType; }
    public void setAlertType(String alertType) { this.alertType = alertType; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public Integer getSeverityLevel() { return severityLevel; }
    public void setSeverityLevel(Integer severityLevel) { this.severityLevel = severityLevel; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}
