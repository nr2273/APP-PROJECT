package com.crimemapper.javafx.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;

public class ApiService {
    
    private final WebClient webClient;
    private final String baseUrl = "http://localhost:8080/api";
    private String authToken;
    
    public ApiService() {
        this.webClient = WebClient.builder()
                .baseUrl(baseUrl)
                .defaultHeader("Content-Type", "application/json")
                .build();
    }
    
    public void setAuthToken(String token) {
        this.authToken = token;
    }
    
    private WebClient.RequestHeadersSpec<?> addAuthHeader(WebClient.RequestHeadersSpec<?> spec) {
        if (authToken != null) {
            return spec.header("Authorization", "Bearer " + authToken);
        }
        return spec;
    }
    
    // Authentication methods
    public Mono<Map<String, Object>> login(String username, String password) {
        Map<String, String> loginRequest = Map.of(
            "username", username,
            "password", password
        );
        
        return webClient.post()
                .uri("/auth/signin")
                .bodyValue(loginRequest)
                .retrieve()
                .bodyToMono(Map.class);
    }
    
    public Mono<String> signup(String username, String email, String password) {
        Map<String, String> signupRequest = Map.of(
            "username", username,
            "email", email,
            "password", password
        );
        
        return webClient.post()
                .uri("/auth/signup")
                .bodyValue(signupRequest)
                .retrieve()
                .bodyToMono(String.class);
    }
    
    // Crime methods
    public Mono<List<Map<String, Object>>> getAllCrimes() {
        return addAuthHeader(webClient.get().uri("/crimes"))
                .retrieve()
                .bodyToFlux(Map.class)
                .collectList();
    }
    
    public Mono<List<Map<String, Object>>> getCrimesInRadius(double latitude, double longitude, double radiusKm) {
        return addAuthHeader(webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/crimes/radius")
                        .queryParam("latitude", latitude)
                        .queryParam("longitude", longitude)
                        .queryParam("radiusKm", radiusKm)
                        .build()))
                .retrieve()
                .bodyToFlux(Map.class)
                .collectList();
    }
    
    public Mono<Map<String, Object>> createCrime(Map<String, Object> crimeData) {
        return addAuthHeader(webClient.post()
                .uri("/crimes")
                .bodyValue(crimeData))
                .retrieve()
                .bodyToMono(Map.class);
    }
    
    // Area methods
    public Mono<List<Map<String, Object>>> getAllAreas() {
        return webClient.get()
                .uri("/areas")
                .retrieve()
                .bodyToFlux(Map.class)
                .collectList();
    }
    
    public Mono<Map<String, Object>> getAreaByName(String name) {
        return webClient.get()
                .uri("/areas/name/" + name)
                .retrieve()
                .bodyToMono(Map.class);
    }
    
    public Mono<List<Map<String, Object>>> getSafestAreas(double minScore) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/areas/safest")
                        .queryParam("minScore", minScore)
                        .build()))
                .retrieve()
                .bodyToFlux(Map.class)
                .collectList();
    }
    
    // Alert methods
    public Mono<List<Map<String, Object>>> getAllAlerts() {
        return addAuthHeader(webClient.get().uri("/alerts"))
                .retrieve()
                .bodyToFlux(Map.class)
                .collectList();
    }
    
    public Mono<Map<String, Object>> createAlert(Map<String, Object> alertData) {
        return addAuthHeader(webClient.post()
                .uri("/alerts")
                .bodyValue(alertData))
                .retrieve()
                .bodyToMono(Map.class);
    }
    
    public Mono<Map<String, Object>> verifyAlert(Long alertId) {
        return addAuthHeader(webClient.post()
                .uri("/alerts/" + alertId + "/verify"))
                .retrieve()
                .bodyToMono(Map.class);
    }
    
    // AI methods
    public Mono<Map<String, Object>> predictCrimeRisk(double latitude, double longitude, String areaName) {
        return webClient.post()
                .uri(uriBuilder -> uriBuilder
                        .path("/ai/predict")
                        .queryParam("latitude", latitude)
                        .queryParam("longitude", longitude)
                        .queryParam("areaName", areaName)
                        .build()))
                .retrieve()
                .bodyToMono(Map.class);
    }
    
    public Mono<Map<String, Object>> getAreaSafetyAnalysis(String areaName) {
        return webClient.get()
                .uri("/ai/area-analysis/" + areaName)
                .retrieve()
                .bodyToMono(Map.class);
    }
    
    public Mono<String> trainModel() {
        return webClient.post()
                .uri("/ai/train-model")
                .retrieve()
                .bodyToMono(String.class);
    }
    
    // Statistics methods
    public Mono<List<Object[]>> getCrimeTypeStatistics() {
        return webClient.get()
                .uri("/crimes/statistics/type")
                .retrieve()
                .bodyToFlux(Object[].class)
                .collectList();
    }
    
    public Mono<List<Object[]>> getDistrictStatistics() {
        return webClient.get()
                .uri("/crimes/statistics/district")
                .retrieve()
                .bodyToFlux(Object[].class)
                .collectList();
    }
    
    public Mono<String> updateSafetyScores() {
        return webClient.post()
                .uri("/areas/update-safety-scores")
                .retrieve()
                .bodyToMono(String.class);
    }
}
