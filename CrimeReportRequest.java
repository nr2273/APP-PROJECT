package com.crimemapper.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public class CrimeReportRequest {
    
    @NotNull
    private Double latitude;
    
    @NotNull
    private Double longitude;
    
    @NotNull
    @Size(max = 100)
    private String crimeType;
    
    @Size(max = 500)
    private String description;
    
    @NotNull
    private Integer severityLevel;
    
    private LocalDateTime occurredAt;
    
    @Size(max = 200)
    private String address;
    
    @Size(max = 100)
    private String district;
    
    @Size(max = 100)
    private String city;
    
    // Constructors
    public CrimeReportRequest() {}
    
    public CrimeReportRequest(Double latitude, Double longitude, String crimeType, 
                             String description, Integer severityLevel, LocalDateTime occurredAt,
                             String address, String district, String city) {
        this.latitude = latitude;
        this.longitude = longitude;
        this.crimeType = crimeType;
        this.description = description;
        this.severityLevel = severityLevel;
        this.occurredAt = occurredAt;
        this.address = address;
        this.district = district;
        this.city = city;
    }
    
    // Getters and Setters
    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }
    
    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }
    
    public String getCrimeType() { return crimeType; }
    public void setCrimeType(String crimeType) { this.crimeType = crimeType; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public Integer getSeverityLevel() { return severityLevel; }
    public void setSeverityLevel(Integer severityLevel) { this.severityLevel = severityLevel; }
    
    public LocalDateTime getOccurredAt() { return occurredAt; }
    public void setOccurredAt(LocalDateTime occurredAt) { this.occurredAt = occurredAt; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }
    
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
}
