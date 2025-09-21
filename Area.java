package com.crimemapper.javafx.model;

import javafx.beans.property.*;

public class Area {
    private final StringProperty name;
    private final DoubleProperty centerLatitude;
    private final DoubleProperty centerLongitude;
    private final DoubleProperty safetyScore;
    private final DoubleProperty crimeDensity;
    
    public Area() {
        this.name = new SimpleStringProperty();
        this.centerLatitude = new SimpleDoubleProperty();
        this.centerLongitude = new SimpleDoubleProperty();
        this.safetyScore = new SimpleDoubleProperty();
        this.crimeDensity = new SimpleDoubleProperty();
    }
    
    public Area(String name, double centerLatitude, double centerLongitude, double safetyScore, double crimeDensity) {
        this.name = new SimpleStringProperty(name);
        this.centerLatitude = new SimpleDoubleProperty(centerLatitude);
        this.centerLongitude = new SimpleDoubleProperty(centerLongitude);
        this.safetyScore = new SimpleDoubleProperty(safetyScore);
        this.crimeDensity = new SimpleDoubleProperty(crimeDensity);
    }
    
    // Getters and Setters
    public String getName() { return name.get(); }
    public void setName(String name) { this.name.set(name); }
    public StringProperty nameProperty() { return name; }
    
    public double getCenterLatitude() { return centerLatitude.get(); }
    public void setCenterLatitude(double centerLatitude) { this.centerLatitude.set(centerLatitude); }
    public DoubleProperty centerLatitudeProperty() { return centerLatitude; }
    
    public double getCenterLongitude() { return centerLongitude.get(); }
    public void setCenterLongitude(double centerLongitude) { this.centerLongitude.set(centerLongitude); }
    public DoubleProperty centerLongitudeProperty() { return centerLongitude; }
    
    public double getSafetyScore() { return safetyScore.get(); }
    public void setSafetyScore(double safetyScore) { this.safetyScore.set(safetyScore); }
    public DoubleProperty safetyScoreProperty() { return safetyScore; }
    
    public double getCrimeDensity() { return crimeDensity.get(); }
    public void setCrimeDensity(double crimeDensity) { this.crimeDensity.set(crimeDensity); }
    public DoubleProperty crimeDensityProperty() { return crimeDensity; }
}
