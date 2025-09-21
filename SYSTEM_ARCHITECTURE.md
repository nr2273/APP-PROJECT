# CrimeMapper System Architecture

## Overview

CrimeMapper is a comprehensive full-stack Java application designed for intelligent crime pattern detection and urban safety management. The system follows a layered architecture pattern with clear separation of concerns.

## Architecture Diagram

```
┌─────────────────────────────────────────────────────────────────┐
│                        CLIENT LAYER                            │
├─────────────────────────────────────────────────────────────────┤
│  JavaFX Desktop App  │  Web Browser  │  Mobile App (Future)    │
│  - Dashboard UI      │  - Admin Panel │  - Native Mobile       │
│  - Interactive Maps  │  - Reports     │  - Push Notifications   │
│  - Real-time Charts  │  - Analytics   │  - Location Services    │
└─────────────────────────────────────────────────────────────────┘
                                    │
                                    ▼
┌─────────────────────────────────────────────────────────────────┐
│                      PRESENTATION LAYER                        │
├─────────────────────────────────────────────────────────────────┤
│                    REST API Controllers                        │
│  ┌─────────────┐ ┌─────────────┐ ┌─────────────┐ ┌─────────────┐│
│  │ Auth        │ │ Crime       │ │ Area        │ │ Alert       ││
│  │ Controller  │ │ Controller  │ │ Controller  │ │ Controller  ││
│  └─────────────┘ └─────────────┘ └─────────────┘ └─────────────┘│
│  ┌─────────────┐ ┌─────────────┐                               │
│  │ AI          │ │ Admin       │                               │
│  │ Controller  │ │ Controller  │                               │
│  └─────────────┘ └─────────────┘                               │
└─────────────────────────────────────────────────────────────────┘
                                    │
                                    ▼
┌─────────────────────────────────────────────────────────────────┐
│                       BUSINESS LAYER                           │
├─────────────────────────────────────────────────────────────────┤
│                        Service Layer                           │
│  ┌─────────────┐ ┌─────────────┐ ┌─────────────┐ ┌─────────────┐│
│  │ User        │ │ Crime       │ │ Area        │ │ Alert       ││
│  │ Service     │ │ Service     │ │ Service     │ │ Service     ││
│  └─────────────┘ └─────────────┘ └─────────────┘ └─────────────┘│
│  ┌─────────────┐ ┌─────────────┐                               │
│  │ Crime       │ │ Data        │                               │
│  │ Prediction  │ │ Init        │                               │
│  │ Service     │ │ Service     │                               │
│  └─────────────┘ └─────────────┘                               │
└─────────────────────────────────────────────────────────────────┘
                                    │
                                    ▼
┌─────────────────────────────────────────────────────────────────┐
│                        DATA LAYER                              │
├─────────────────────────────────────────────────────────────────┤
│                      Repository Layer                          │
│  ┌─────────────┐ ┌─────────────┐ ┌─────────────┐ ┌─────────────┐│
│  │ User        │ │ Crime       │ │ Area        │ │ Alert       ││
│  │ Repository  │ │ Repository  │ │ Repository  │ │ Repository  ││
│  └─────────────┘ └─────────────┘ └─────────────┘ └─────────────┘│
│                                                                 │
│  ┌─────────────────────────────────────────────────────────────┐│
│  │                    Database Layer                          ││
│  │  ┌─────────────┐ ┌─────────────┐ ┌─────────────┐          ││
│  │  │ H2 (Dev)    │ │ MySQL       │ │ PostgreSQL  │          ││
│  │  │ In-Memory   │ │ Production  │ │ Production  │          ││
│  │  └─────────────┘ └─────────────┘ └─────────────┘          ││
│  └─────────────────────────────────────────────────────────────┘│
└─────────────────────────────────────────────────────────────────┘
                                    │
                                    ▼
┌─────────────────────────────────────────────────────────────────┐
│                      EXTERNAL SERVICES                         │
├─────────────────────────────────────────────────────────────────┤
│  ┌─────────────┐ ┌─────────────┐ ┌─────────────┐ ┌─────────────┐│
│  │ Google      │ │ Weather     │ │ Police      │ │ Emergency   ││
│  │ Maps API    │ │ API         │ │ Department  │ │ Services    ││
│  │ (Future)    │ │ (Future)    │ │ API         │ │ API         ││
│  │             │ │             │ │ (Future)    │ │ (Future)    ││
│  └─────────────┘ └─────────────┘ └─────────────┘ └─────────────┘│
└─────────────────────────────────────────────────────────────────┘
```

## Component Details

### 1. Client Layer

#### JavaFX Desktop Application
- **Technology**: JavaFX 21
- **Purpose**: Primary user interface for crime mapping and analysis
- **Features**:
  - Interactive dashboard with real-time charts
  - Map visualization with crime overlays
  - Citizen alert management
  - Admin panel for data management

#### Web Interface (Future)
- **Technology**: React/Angular with Spring MVC
- **Purpose**: Web-based access for broader user base
- **Features**:
  - Responsive design for mobile and desktop
  - Real-time data updates
  - Advanced analytics dashboard

### 2. Presentation Layer

#### REST API Controllers
- **AuthController**: User authentication and authorization
- **CrimeController**: Crime data management and reporting
- **AreaController**: Geographic area management and safety scoring
- **CitizenAlertController**: Community alert system
- **AIController**: AI/ML prediction endpoints
- **AdminController**: Administrative functions

#### Security Layer
- **Spring Security**: Authentication and authorization
- **JWT Tokens**: Stateless authentication
- **CORS Configuration**: Cross-origin resource sharing
- **Role-based Access Control**: User and Admin roles

### 3. Business Layer

#### Service Layer
- **UserService**: User management and authentication
- **CrimeService**: Crime data processing and analysis
- **AreaService**: Area management and safety calculations
- **CitizenAlertService**: Alert processing and verification
- **CrimePredictionService**: AI/ML model management
- **DataInitializationService**: Sample data generation

#### AI/ML Components
- **Weka Integration**: Machine learning algorithms
- **Smile Library**: Statistical machine learning
- **Random Forest Model**: Crime prediction algorithm
- **Feature Engineering**: Data preprocessing for ML models

### 4. Data Layer

#### Repository Layer
- **Spring Data JPA**: Data access abstraction
- **Custom Queries**: Complex spatial and temporal queries
- **Geographic Queries**: Radius-based and boundary-based searches

#### Database Schema
```sql
-- Core Entities
Users (id, username, email, password, role, ...)
Crimes (id, latitude, longitude, crime_type, severity, ...)
Areas (id, name, center_lat, center_lng, safety_score, ...)
CitizenAlerts (id, latitude, longitude, alert_type, status, ...)
AlertVerifications (id, alert_id, user_id, is_confirmed, ...)
```

## Data Flow

### 1. Crime Reporting Flow
```
User Input → CrimeController → CrimeService → CrimeRepository → Database
                ↓
         Notification Service → Real-time Updates → Client Applications
```

### 2. Safety Score Calculation Flow
```
Crime Data → AreaService → Safety Algorithm → Database Update
                ↓
         Cache Update → Real-time Dashboard Refresh
```

### 3. AI Prediction Flow
```
Location Input → CrimePredictionService → ML Model → Risk Assessment
                ↓
         Recommendation Engine → Safety Suggestions
```

## Security Architecture

### Authentication Flow
```
1. User Login → AuthController
2. Credential Validation → UserService
3. JWT Token Generation → JwtUtils
4. Token Storage → Client Application
5. Request Authorization → AuthTokenFilter
```

### Authorization Levels
- **Public Endpoints**: Authentication, public data
- **User Endpoints**: Crime reporting, alert creation
- **Admin Endpoints**: Data management, system configuration

## Performance Considerations

### Caching Strategy
- **Area Safety Scores**: Cached for 5 minutes
- **Crime Statistics**: Cached for 1 hour
- **User Sessions**: JWT tokens with expiration

### Database Optimization
- **Spatial Indexes**: For geographic queries
- **Composite Indexes**: For time-based queries
- **Connection Pooling**: HikariCP for database connections

### API Rate Limiting
- **Authentication**: 5 requests/minute
- **Data Retrieval**: 100 requests/minute
- **Data Modification**: 20 requests/minute

## Scalability Design

### Horizontal Scaling
- **Stateless Design**: JWT-based authentication
- **Database Sharding**: Geographic partitioning
- **Load Balancing**: Multiple application instances

### Vertical Scaling
- **Connection Pooling**: Optimized database connections
- **Memory Management**: Efficient data structures
- **CPU Optimization**: Parallel processing for ML models

## Monitoring and Logging

### Application Monitoring
- **Spring Actuator**: Health checks and metrics
- **Custom Metrics**: Business-specific monitoring
- **Performance Tracking**: Response time monitoring

### Logging Strategy
- **Structured Logging**: JSON format for analysis
- **Log Levels**: DEBUG, INFO, WARN, ERROR
- **Security Logging**: Authentication and authorization events

## Deployment Architecture

### Development Environment
```
Local Machine → H2 Database → Spring Boot DevTools
```

### Production Environment
```
Load Balancer → Multiple App Instances → MySQL/PostgreSQL Cluster
                ↓
         Monitoring → Logging → Backup Systems
```

### Container Deployment
```dockerfile
# Multi-stage Docker build
FROM openjdk:17-jdk-slim AS builder
# Build application

FROM openjdk:17-jre-slim AS runtime
# Deploy application
```

## Integration Points

### External APIs (Future)
- **Google Maps API**: Map visualization and geocoding
- **Weather API**: Weather-based crime prediction
- **Police Department APIs**: Real-time crime data
- **Emergency Services**: Alert escalation

### Data Exchange Formats
- **JSON**: Primary API format
- **GeoJSON**: Geographic data format
- **CSV**: Data export format
- **XML**: Legacy system integration

## Error Handling

### Exception Hierarchy
```
CrimeMapperException (Base)
├── AuthenticationException
├── AuthorizationException
├── DataValidationException
├── ExternalServiceException
└── SystemException
```

### Error Response Format
```json
{
  "error": "Error Type",
  "message": "Human-readable message",
  "details": ["Additional error details"],
  "timestamp": "2024-01-15T16:30:00Z",
  "path": "/api/crimes"
}
```

## Testing Strategy

### Unit Testing
- **Service Layer**: Business logic testing
- **Repository Layer**: Data access testing
- **Controller Layer**: API endpoint testing

### Integration Testing
- **Database Integration**: Repository testing
- **API Integration**: End-to-end testing
- **Security Testing**: Authentication and authorization

### Performance Testing
- **Load Testing**: Concurrent user simulation
- **Stress Testing**: System limits testing
- **Database Performance**: Query optimization testing

## Future Enhancements

### Microservices Architecture
- **Crime Service**: Dedicated crime management
- **Alert Service**: Citizen alert processing
- **AI Service**: Machine learning models
- **Notification Service**: Real-time notifications

### Event-Driven Architecture
- **Apache Kafka**: Event streaming
- **Event Sourcing**: Audit trail and replay
- **CQRS**: Command Query Responsibility Segregation

### Cloud-Native Features
- **Kubernetes**: Container orchestration
- **Service Mesh**: Inter-service communication
- **Cloud Databases**: Managed database services
- **CDN**: Content delivery network
