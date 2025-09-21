package com.crimemapper.javafx.model;

import javafx.beans.property.*;

public class CitizenAlert {
    private final StringProperty alertType;
    private final StringProperty description;
    private final IntegerProperty severityLevel;
    private final StringProperty status;
    private final StringProperty reportedAt;
    
    public CitizenAlert() {
        this.alertType = new SimpleStringProperty();
        this.description = new SimpleStringProperty();
        this.severityLevel = new SimpleIntegerProperty();
        this.status = new SimpleStringProperty();
        this.reportedAt = new SimpleStringProperty();
    }
    
    public CitizenAlert(String alertType, String description, int severityLevel, String status, String reportedAt) {
        this.alertType = new SimpleStringProperty(alertType);
        this.description = new SimpleStringProperty(description);
        this.severityLevel = new SimpleIntegerProperty(severityLevel);
        this.status = new SimpleStringProperty(status);
        this.reportedAt = new SimpleStringProperty(reportedAt);
    }
    
    // Getters and Setters
    public String getAlertType() { return alertType.get(); }
    public void setAlertType(String alertType) { this.alertType.set(alertType); }
    public StringProperty alertTypeProperty() { return alertType; }
    
    public String getDescription() { return description.get(); }
    public void setDescription(String description) { this.description.set(description); }
    public StringProperty descriptionProperty() { return description; }
    
    public int getSeverityLevel() { return severityLevel.get(); }
    public void setSeverityLevel(int severityLevel) { this.severityLevel.set(severityLevel); }
    public IntegerProperty severityLevelProperty() { return severityLevel; }
    
    public String getStatus() { return status.get(); }
    public void setStatus(String status) { this.status.set(status); }
    public StringProperty statusProperty() { return status; }
    
    public String getReportedAt() { return reportedAt.get(); }
    public void setReportedAt(String reportedAt) { this.reportedAt.set(reportedAt); }
    public StringProperty reportedAtProperty() { return reportedAt; }
}
