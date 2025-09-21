package com.crimemapper.javafx.controller;

import com.crimemapper.javafx.service.ApiService;
import com.crimemapper.javafx.model.Crime;
import com.crimemapper.javafx.model.Area;
import com.crimemapper.javafx.model.CitizenAlert;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;

import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.ResourceBundle;

public class MainDashboardController implements Initializable {
    
    @FXML private TabPane mainTabPane;
    @FXML private Tab dashboardTab;
    @FXML private Tab mapTab;
    @FXML private Tab alertsTab;
    @FXML private Tab adminTab;
    
    // Dashboard Tab
    @FXML private Label totalCrimesLabel;
    @FXML private Label totalAlertsLabel;
    @FXML private Label avgSafetyScoreLabel;
    @FXML private Label lastUpdatedLabel;
    @FXML private PieChart crimeTypeChart;
    @FXML private BarChart<String, Number> districtChart;
    @FXML private LineChart<String, Number> safetyTrendChart;
    
    // Map Tab
    @FXML private WebView mapWebView;
    @FXML private TextField searchField;
    @FXML private Button searchButton;
    @FXML private ComboBox<String> areaComboBox;
    @FXML private Slider radiusSlider;
    @FXML private Label radiusLabel;
    
    // Alerts Tab
    @FXML private TableView<CitizenAlert> alertsTable;
    @FXML private TableColumn<CitizenAlert, String> alertTypeColumn;
    @FXML private TableColumn<CitizenAlert, String> descriptionColumn;
    @FXML private TableColumn<CitizenAlert, Integer> alertSeverityColumn;
    @FXML private TableColumn<CitizenAlert, String> statusColumn;
    @FXML private TableColumn<CitizenAlert, String> alertReportedAtColumn;
    @FXML private Button refreshAlertsButton;
    @FXML private Button createAlertButton;
    
    // Admin Tab
    @FXML private TableView<Crime> crimesTable;
    @FXML private TableColumn<Crime, String> crimeTypeColumn;
    @FXML private TableColumn<Crime, String> locationColumn;
    @FXML private TableColumn<Crime, Integer> crimeSeverityColumn;
    @FXML private TableColumn<Crime, String> crimeReportedAtColumn;
    @FXML private TableColumn<Crime, Boolean> verifiedColumn;
    @FXML private Button refreshCrimesButton;
    @FXML private Button trainModelButton;
    @FXML private Button updateSafetyScoresButton;
    
    // Login Panel
    @FXML private AnchorPane loginPanel;
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Button loginButton;
    @FXML private Label loginErrorLabel;
    
    private ApiService apiService;
    private ObservableList<CitizenAlert> alertsData;
    private ObservableList<Crime> crimesData;
    private ObservableList<Area> areasData;
    private String authToken;
    
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        apiService = new ApiService();
        alertsData = FXCollections.observableArrayList();
        crimesData = FXCollections.observableArrayList();
        areasData = FXCollections.observableArrayList();
        
        setupUI();
        loadInitialData();
    }
    
    private void setupUI() {
        // Setup radius slider
        radiusSlider.setMin(0.5);
        radiusSlider.setMax(10.0);
        radiusSlider.setValue(2.0);
        radiusSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            radiusLabel.setText(String.format("%.1f km", newVal.doubleValue()));
        });
        radiusLabel.setText("2.0 km");
        
        // Setup alerts table
        alertTypeColumn.setCellValueFactory(new PropertyValueFactory<>("alertType"));
        descriptionColumn.setCellValueFactory(new PropertyValueFactory<>("description"));
        alertSeverityColumn.setCellValueFactory(new PropertyValueFactory<>("severityLevel"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        alertReportedAtColumn.setCellValueFactory(new PropertyValueFactory<>("reportedAt"));
        alertsTable.setItems(alertsData);
        
        // Setup crimes table
        crimeTypeColumn.setCellValueFactory(new PropertyValueFactory<>("crimeType"));
        locationColumn.setCellValueFactory(new PropertyValueFactory<>("address"));
        crimeSeverityColumn.setCellValueFactory(new PropertyValueFactory<>("severityLevel"));
        crimeReportedAtColumn.setCellValueFactory(new PropertyValueFactory<>("occurredAt"));
        verifiedColumn.setCellValueFactory(new PropertyValueFactory<>("isVerified"));
        crimesTable.setItems(crimesData);
        
        // Setup area combo box
        areaComboBox.setItems(FXCollections.observableArrayList(
            "Downtown", "Central Park", "Brooklyn Heights", "Queens Village", 
            "Bronx Park", "Financial District", "East Village", "Williamsburg"
        ));
        
        // Setup map
        WebEngine webEngine = mapWebView.getEngine();
        webEngine.load(getClass().getResource("/html/map.html").toExternalForm());
        
        // Initially show login panel
        loginPanel.setVisible(true);
        mainTabPane.setVisible(false);
    }
    
    private void loadInitialData() {
        // Load areas for combo box
        loadAreas();
        
        // Load dashboard statistics
        loadDashboardData();
    }
    
    private void loadAreas() {
        // This would load from API in a real implementation
        Platform.runLater(() -> {
            // For demo purposes, we'll use hardcoded data
        });
    }
    
    private void loadDashboardData() {
        // Load crime statistics
        loadCrimeStatistics();
        
        // Load safety trends
        loadSafetyTrends();
        
        // Update last updated time
        lastUpdatedLabel.setText("Last updated: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
    }
    
    private void loadCrimeStatistics() {
        // Create sample data for charts
        ObservableList<PieChart.Data> crimeTypeData = FXCollections.observableArrayList(
            new PieChart.Data("Theft", 35),
            new PieChart.Data("Assault", 20),
            new PieChart.Data("Burglary", 15),
            new PieChart.Data("Robbery", 10),
            new PieChart.Data("Vandalism", 12),
            new PieChart.Data("Other", 8)
        );
        crimeTypeChart.setData(crimeTypeData);
        
        // District chart
        XYChart.Series<String, Number> districtSeries = new XYChart.Series<>();
        districtSeries.setName("Crimes by District");
        districtSeries.getData().add(new XYChart.Data<>("Manhattan", 150));
        districtSeries.getData().add(new XYChart.Data<>("Brooklyn", 120));
        districtSeries.getData().add(new XYChart.Data<>("Queens", 80));
        districtSeries.getData().add(new XYChart.Data<>("Bronx", 60));
        
        districtChart.getData().clear();
        districtChart.getData().add(districtSeries);
        
        // Update summary labels
        totalCrimesLabel.setText("410");
        totalAlertsLabel.setText("25");
        avgSafetyScoreLabel.setText("72.5");
    }
    
    private void loadSafetyTrends() {
        XYChart.Series<String, Number> safetySeries = new XYChart.Series<>();
        safetySeries.setName("Safety Score Trend");
        
        // Sample trend data for last 7 days
        String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};
        double[] scores = {70.2, 71.5, 69.8, 72.1, 73.4, 71.9, 72.5};
        
        for (int i = 0; i < days.length; i++) {
            safetySeries.getData().add(new XYChart.Data<>(days[i], scores[i]));
        }
        
        safetyTrendChart.getData().clear();
        safetyTrendChart.getData().add(safetySeries);
    }
    
    @FXML
    private void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();
        
        if (username.isEmpty() || password.isEmpty()) {
            loginErrorLabel.setText("Please enter username and password");
            return;
        }
        
        // In a real implementation, this would call the API
        // For demo purposes, we'll simulate a successful login
        if (username.equals("admin") && password.equals("admin123")) {
            authToken = "demo_token";
            loginPanel.setVisible(false);
            mainTabPane.setVisible(true);
            loadAllData();
        } else {
            loginErrorLabel.setText("Invalid username or password");
        }
    }
    
    private void loadAllData() {
        loadAlerts();
        loadCrimes();
    }
    
    @FXML
    private void handleSearch() {
        String searchTerm = searchField.getText();
        if (!searchTerm.isEmpty()) {
            // Implement search functionality
            System.out.println("Searching for: " + searchTerm);
        }
    }
    
    @FXML
    private void handleAreaSelection() {
        String selectedArea = areaComboBox.getSelectionModel().getSelectedItem();
        if (selectedArea != null) {
            // Update map to show selected area
            System.out.println("Selected area: " + selectedArea);
        }
    }
    
    @FXML
    private void handleRefreshAlerts() {
        loadAlerts();
    }
    
    @FXML
    private void handleCreateAlert() {
        // Open create alert dialog
        System.out.println("Create alert dialog");
    }
    
    @FXML
    private void handleRefreshCrimes() {
        loadCrimes();
    }
    
    @FXML
    private void handleTrainModel() {
        // Train AI model
        System.out.println("Training AI model...");
        trainModelButton.setText("Training...");
        trainModelButton.setDisable(true);
        
        // Simulate training process
        Platform.runLater(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            trainModelButton.setText("Train Model");
            trainModelButton.setDisable(false);
            System.out.println("Model training completed");
        });
    }
    
    @FXML
    private void handleUpdateSafetyScores() {
        // Update safety scores
        System.out.println("Updating safety scores...");
        updateSafetyScoresButton.setText("Updating...");
        updateSafetyScoresButton.setDisable(true);
        
        // Simulate update process
        Platform.runLater(() -> {
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            updateSafetyScoresButton.setText("Update Safety Scores");
            updateSafetyScoresButton.setDisable(false);
            loadDashboardData(); // Refresh dashboard
            System.out.println("Safety scores updated");
        });
    }
    
    private void loadAlerts() {
        // In a real implementation, this would load from API
        alertsData.clear();
        
        // Add sample data
        alertsData.add(new CitizenAlert("Suspicious Activity", "Group of people acting suspiciously near the park", 3, "PENDING", "2024-01-15 14:30"));
        alertsData.add(new CitizenAlert("Broken Streetlight", "Streetlight not working on Main Street", 2, "VERIFIED", "2024-01-15 12:15"));
        alertsData.add(new CitizenAlert("Noise Complaint", "Loud music from apartment building", 2, "RESOLVED", "2024-01-15 10:45"));
    }
    
    private void loadCrimes() {
        // In a real implementation, this would load from API
        crimesData.clear();
        
        // Add sample data
        crimesData.add(new Crime("THEFT", "123 Main St, Downtown", 3, "2024-01-15 16:20", true));
        crimesData.add(new Crime("ASSAULT", "456 Oak Ave, Brooklyn Heights", 4, "2024-01-15 15:10", false));
        crimesData.add(new Crime("BURGLARY", "789 Pine St, Queens Village", 4, "2024-01-15 13:45", true));
        crimesData.add(new Crime("VANDALISM", "321 Elm St, Central Park", 2, "2024-01-15 11:30", true));
    }
}
