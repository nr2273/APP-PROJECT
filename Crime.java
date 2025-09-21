package com.crimemapper.javafx.model;

import javafx.beans.property.*;

public class Crime {
    private final StringProperty crimeType;
    private final StringProperty address;
    private final IntegerProperty severityLevel;
    private final StringProperty occurredAt;
    private final BooleanProperty isVerified;
    
    public Crime() {
        this.crimeType = new SimpleStringProperty();
        this.address = new SimpleStringProperty();
        this.severityLevel = new SimpleIntegerProperty();
        this.occurredAt = new SimpleStringProperty();
        this.isVerified = new SimpleBooleanProperty();
    }
    
    public Crime(String crimeType, String address, int severityLevel, String occurredAt, boolean isVerified) {
        this.crimeType = new SimpleStringProperty(crimeType);
        this.address = new SimpleStringProperty(address);
        this.severityLevel = new SimpleIntegerProperty(severityLevel);
        this.occurredAt = new SimpleStringProperty(occurredAt);
        this.isVerified = new SimpleBooleanProperty(isVerified);
    }
    
    // Getters and Setters
    public String getCrimeType() { return crimeType.get(); }
    public void setCrimeType(String crimeType) { this.crimeType.set(crimeType); }
    public StringProperty crimeTypeProperty() { return crimeType; }
    
    public String getAddress() { return address.get(); }
    public void setAddress(String address) { this.address.set(address); }
    public StringProperty addressProperty() { return address; }
    
    public int getSeverityLevel() { return severityLevel.get(); }
    public void setSeverityLevel(int severityLevel) { this.severityLevel.set(severityLevel); }
    public IntegerProperty severityLevelProperty() { return severityLevel; }
    
    public String getOccurredAt() { return occurredAt.get(); }
    public void setOccurredAt(String occurredAt) { this.occurredAt.set(occurredAt); }
    public StringProperty occurredAtProperty() { return occurredAt; }
    
    public boolean getIsVerified() { return isVerified.get(); }
    public void setIsVerified(boolean isVerified) { this.isVerified.set(isVerified); }
    public BooleanProperty isVerifiedProperty() { return isVerified; }
}
