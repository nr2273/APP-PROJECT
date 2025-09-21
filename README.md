# CrimeMapper - Intelligent Crime Pattern Detection System

A comprehensive Java-based full-stack application that provides AI-powered crime prediction, real-time safety scoring, safe-path navigation, and community-verified citizen alerts.

## 🚀 Features

### Core Functionality
- **Safety Index Dashboard** - Real-time safety scores for different areas
- **Safe-Path Navigator** - AI-powered route planning with safety considerations
- **AI Crime Prediction** - Machine learning models for crime risk assessment
- **Citizen Alerts** - Community-driven incident reporting and verification
- **Admin Panel** - Comprehensive management interface for data and reports
- **Authentication System** - Role-based access control (User/Admin)

### Technical Features
- **RESTful APIs** - Complete backend API for mobile and web integration
- **Real-time Data** - Live updates of crime statistics and safety scores
- **Interactive Maps** - Visual representation of crime data and safe routes
- **Data Analytics** - Comprehensive crime pattern analysis and reporting

## 🛠️ Tech Stack

### Backend
- **Java 17** - Core application language
- **Spring Boot 3.2.0** - Application framework
- **Spring Security** - Authentication and authorization
- **Spring Data JPA** - Database operations
- **Hibernate** - ORM framework
- **JWT** - Token-based authentication

### Frontend
- **JavaFX 21** - Desktop application UI
- **FXML** - UI layout and styling
- **Charts** - Data visualization components

### Database
- **H2 Database** - In-memory database for development
- **MySQL/PostgreSQL** - Production database support

### AI/ML
- **Weka** - Machine learning algorithms
- **Smile** - Statistical machine learning
- **Random Forest** - Crime prediction model

### Build & Deployment
- **Maven** - Dependency management and build tool
- **Docker** - Containerization support
- **Apache Tomcat** - Application server

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- Git

## 🚀 Quick Start

### 1. Clone the Repository
```bash
git clone <repository-url>
cd crime-mapper
```

### 2. Build the Application
```bash
mvn clean install
```

### 3. Run the Backend Server
```bash
mvn spring-boot:run
```

The backend server will start on `http://localhost:8080`

### 4. Run the JavaFX Desktop Application
```bash
mvn javafx:run
```

### 5. Access the Application
- **Backend API**: http://localhost:8080/api
- **H2 Database Console**: http://localhost:8080/h2-console
- **JavaFX Desktop App**: Launches automatically

## 🔐 Default Credentials

### Admin User
- **Username**: admin
- **Password**: admin123

### Regular Users
- **Username**: john_doe, jane_smith, mike_wilson, sarah_jones, david_brown
- **Password**: password123

## 📊 Sample Data

The application comes pre-loaded with:
- **500+ Crime Records** - Historical crime data across NYC areas
- **8 Areas** - Different neighborhoods with safety scores
- **25+ Citizen Alerts** - Community-reported incidents
- **5 Users** - Sample user accounts for testing

## 🗺️ API Endpoints

### Authentication
- `POST /api/auth/signin` - User login
- `POST /api/auth/signup` - User registration

### Crimes
- `GET /api/crimes` - Get all crimes
- `GET /api/crimes/radius` - Get crimes within radius
- `POST /api/crimes` - Report new crime
- `GET /api/crimes/statistics/type` - Crime type statistics

### Areas
- `GET /api/areas` - Get all areas
- `GET /api/areas/safest` - Get safest areas
- `POST /api/areas/update-safety-scores` - Update safety scores

### Citizen Alerts
- `GET /api/alerts` - Get all alerts
- `POST /api/alerts` - Create new alert
- `POST /api/alerts/{id}/verify` - Verify alert

### AI/ML
- `POST /api/ai/predict` - Predict crime risk
- `GET /api/ai/area-analysis/{areaName}` - Area safety analysis
- `POST /api/ai/train-model` - Train prediction model

## 🏗️ Project Structure

```
src/
├── main/
│   ├── java/com/crimemapper/
│   │   ├── entity/          # JPA entities
│   │   ├── repository/      # Data repositories
│   │   ├── service/         # Business logic
│   │   ├── controller/      # REST controllers
│   │   ├── security/        # Security configuration
│   │   ├── config/          # Application configuration
│   │   ├── dto/             # Data transfer objects
│   │   └── javafx/          # JavaFX desktop application
│   └── resources/
│       ├── fxml/            # JavaFX UI layouts
│       ├── html/            # Web resources
│       └── application.properties
└── test/                    # Test files
```

## 🤖 AI/ML Features

### Crime Prediction Model
- **Algorithm**: Random Forest
- **Features**: Location, time, crime type, area characteristics
- **Output**: Risk score (0-100) and severity prediction
- **Training**: Automatic model training with historical data

### Safety Score Calculation
- **Factors**: Crime density, severity, recency, area characteristics
- **Scale**: 0-100 (higher is safer)
- **Update**: Real-time calculation based on recent crimes

## 🗄️ Database Schema

### Core Entities
- **User** - User accounts and authentication
- **Crime** - Crime incident records
- **Area** - Geographic areas with safety scores
- **CitizenAlert** - Community-reported incidents
- **AlertVerification** - Alert verification records

## 🔧 Configuration

### Application Properties
```properties
# Server
server.port=8080

# Database
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.username=sa
spring.datasource.password=password

# JWT
app.jwtSecret=mySecretKey
app.jwtExpirationMs=86400000
```

## 🚀 Deployment

### Docker Deployment
```bash
# Build Docker image
docker build -t crime-mapper .

# Run container
docker run -p 8080:8080 crime-mapper
```

### Production Database
Update `application.properties` to use MySQL or PostgreSQL:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/crimemapper
spring.datasource.username=your_username
spring.datasource.password=your_password
```

## 📈 Monitoring

### Health Checks
- **Health Endpoint**: http://localhost:8080/actuator/health
- **Metrics**: http://localhost:8080/actuator/metrics
- **Info**: http://localhost:8080/actuator/info

## 🧪 Testing

### Run Tests
```bash
mvn test
```

### API Testing
Use the provided Postman collection or test endpoints directly:
```bash
# Test login
curl -X POST http://localhost:8080/api/auth/signin \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}'
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🆘 Support

For support and questions:
- Create an issue in the repository
- Check the documentation
- Review the API endpoints

## 🔮 Future Enhancements

- **Mobile App** - React Native or Flutter mobile application
- **Real-time Notifications** - WebSocket-based alerts
- **Advanced ML Models** - Deep learning for better predictions
- **Integration** - Police department data integration
- **Multi-language Support** - Internationalization
- **Advanced Analytics** - Business intelligence dashboard

---

**CrimeMapper** - Making cities safer through intelligent crime pattern detection and community engagement.
