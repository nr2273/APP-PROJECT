package com.crimemapper.service;

import com.crimemapper.entity.Area;
import com.crimemapper.entity.Crime;
import com.crimemapper.entity.User;
import com.crimemapper.repository.AreaRepository;
import com.crimemapper.repository.CrimeRepository;
import com.crimemapper.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

@Service
public class DataInitializationService implements CommandLineRunner {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private AreaRepository areaRepository;
    
    @Autowired
    private CrimeRepository crimeRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    private final Random random = new Random();
    
    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            initializeUsers();
        }
        
        if (areaRepository.count() == 0) {
            initializeAreas();
        }
        
        if (crimeRepository.count() == 0) {
            initializeCrimes();
        }
    }
    
    private void initializeUsers() {
        // Create admin user
        User admin = new User();
        admin.setUsername("admin");
        admin.setEmail("admin@crimemapper.com");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setRole(User.Role.ADMIN);
        admin.setFirstName("Admin");
        admin.setLastName("User");
        admin.setPhoneNumber("+1-555-0001");
        userRepository.save(admin);
        
        // Create regular users
        List<String[]> users = Arrays.asList(
            new String[]{"john_doe", "john@example.com", "John", "Doe", "+1-555-0002"},
            new String[]{"jane_smith", "jane@example.com", "Jane", "Smith", "+1-555-0003"},
            new String[]{"mike_wilson", "mike@example.com", "Mike", "Wilson", "+1-555-0004"},
            new String[]{"sarah_jones", "sarah@example.com", "Sarah", "Jones", "+1-555-0005"},
            new String[]{"david_brown", "david@example.com", "David", "Brown", "+1-555-0006"}
        );
        
        for (String[] userData : users) {
            User user = new User();
            user.setUsername(userData[0]);
            user.setEmail(userData[1]);
            user.setPassword(passwordEncoder.encode("password123"));
            user.setRole(User.Role.USER);
            user.setFirstName(userData[2]);
            user.setLastName(userData[3]);
            user.setPhoneNumber(userData[4]);
            userRepository.save(user);
        }
        
        System.out.println("Initialized " + (users.size() + 1) + " users");
    }
    
    private void initializeAreas() {
        List<Area> areas = Arrays.asList(
            createArea("Downtown", 40.7589, -73.9851, 2.0, "Manhattan", "New York"),
            createArea("Central Park", 40.7829, -73.9654, 3.5, "Manhattan", "New York"),
            createArea("Brooklyn Heights", 40.6962, -73.9969, 1.5, "Brooklyn", "New York"),
            createArea("Queens Village", 40.7282, -73.7949, 2.5, "Queens", "New York"),
            createArea("Bronx Park", 40.8610, -73.8750, 2.0, "Bronx", "New York"),
            createArea("Financial District", 40.7074, -74.0113, 1.0, "Manhattan", "New York"),
            createArea("East Village", 40.7282, -73.9843, 1.5, "Manhattan", "New York"),
            createArea("Williamsburg", 40.7081, -73.9571, 2.0, "Brooklyn", "New York")
        );
        
        for (Area area : areas) {
            // Set initial safety scores (will be updated by the service)
            area.setSafetyScore(70.0 + random.nextDouble() * 25.0);
            area.setCrimeDensity(random.nextDouble() * 5.0);
            areaRepository.save(area);
        }
        
        System.out.println("Initialized " + areas.size() + " areas");
    }
    
    private Area createArea(String name, double lat, double lng, double radius, String district, String city) {
        Area area = new Area();
        area.setName(name);
        area.setCenterLatitude(lat);
        area.setCenterLongitude(lng);
        area.setRadiusKm(radius);
        area.setDistrict(district);
        area.setCity(city);
        return area;
    }
    
    private void initializeCrimes() {
        List<Area> areas = areaRepository.findAll();
        List<String> crimeTypes = Arrays.asList("THEFT", "ASSAULT", "BURGLARY", "ROBBERY", "VANDALISM", "FRAUD", "DRUG_OFFENSE", "DUI");
        List<String> descriptions = Arrays.asList(
            "Theft of personal property", "Physical assault incident", "Residential burglary", 
            "Street robbery", "Property vandalism", "Credit card fraud", "Drug possession", 
            "Driving under influence", "Shoplifting incident", "Domestic violence"
        );
        
        int crimeCount = 0;
        
        // Generate crimes for the last 6 months
        for (int i = 0; i < 500; i++) {
            Area area = areas.get(random.nextInt(areas.size()));
            
            // Generate random coordinates within the area
            double lat = area.getCenterLatitude() + (random.nextDouble() - 0.5) * 0.02;
            double lng = area.getCenterLongitude() + (random.nextDouble() - 0.5) * 0.02;
            
            Crime crime = new Crime();
            crime.setLatitude(lat);
            crime.setLongitude(lng);
            crime.setCrimeType(crimeTypes.get(random.nextInt(crimeTypes.size())));
            crime.setDescription(descriptions.get(random.nextInt(descriptions.size())));
            crime.setSeverityLevel(1 + random.nextInt(5)); // 1-5 scale
            crime.setOccurredAt(LocalDateTime.now().minusDays(random.nextInt(180))); // Last 6 months
            crime.setAddress(generateRandomAddress(area.getName()));
            crime.setDistrict(area.getDistrict());
            crime.setCity(area.getCity());
            crime.setIsVerified(random.nextBoolean()); // Random verification status
            
            crimeRepository.save(crime);
            crimeCount++;
        }
        
        System.out.println("Initialized " + crimeCount + " crimes");
    }
    
    private String generateRandomAddress(String areaName) {
        List<String> streetNames = Arrays.asList("Main St", "Oak Ave", "Pine St", "Elm St", "Maple Ave", "Cedar St", "First St", "Second Ave");
        int streetNumber = 100 + random.nextInt(900);
        String streetName = streetNames.get(random.nextInt(streetNames.size()));
        return streetNumber + " " + streetName + ", " + areaName;
    }
}
