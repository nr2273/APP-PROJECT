# CrimeMapper API Documentation

## Base URL
```
http://localhost:8080/api
```

## Authentication

All protected endpoints require a JWT token in the Authorization header:
```
Authorization: Bearer <your-jwt-token>
```

## Authentication Endpoints

### POST /auth/signin
User login endpoint.

**Request Body:**
```json
{
  "username": "admin",
  "password": "admin123"
}
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzUxMiJ9...",
  "type": "Bearer",
  "id": 1,
  "username": "admin",
  "email": "admin@crimemapper.com",
  "roles": ["ROLE_ADMIN"]
}
```

### POST /auth/signup
User registration endpoint.

**Request Body:**
```json
{
  "username": "newuser",
  "email": "user@example.com",
  "password": "password123",
  "firstName": "John",
  "lastName": "Doe",
  "phoneNumber": "+1-555-0123"
}
```

**Response:**
```json
"User registered successfully!"
```

## Crime Endpoints

### GET /crimes
Get all crime records.

**Query Parameters:**
- `page` (optional): Page number for pagination
- `size` (optional): Number of records per page

**Response:**
```json
[
  {
    "id": 1,
    "latitude": 40.7589,
    "longitude": -73.9851,
    "crimeType": "THEFT",
    "description": "Theft of personal property",
    "severityLevel": 3,
    "occurredAt": "2024-01-15T14:30:00",
    "reportedAt": "2024-01-15T14:35:00",
    "address": "123 Main St, Downtown",
    "district": "Manhattan",
    "city": "New York",
    "isVerified": true
  }
]
```

### GET /crimes/{id}
Get a specific crime record by ID.

**Response:**
```json
{
  "id": 1,
  "latitude": 40.7589,
  "longitude": -73.9851,
  "crimeType": "THEFT",
  "description": "Theft of personal property",
  "severityLevel": 3,
  "occurredAt": "2024-01-15T14:30:00",
  "reportedAt": "2024-01-15T14:35:00",
  "address": "123 Main St, Downtown",
  "district": "Manhattan",
  "city": "New York",
  "isVerified": true
}
```

### GET /crimes/radius
Get crimes within a specified radius.

**Query Parameters:**
- `latitude` (required): Center latitude
- `longitude` (required): Center longitude
- `radiusKm` (required): Radius in kilometers

**Example:**
```
GET /crimes/radius?latitude=40.7589&longitude=-73.9851&radiusKm=2.0
```

### GET /crimes/type/{crimeType}
Get crimes by type.

**Path Parameters:**
- `crimeType`: Type of crime (THEFT, ASSAULT, BURGLARY, etc.)

### GET /crimes/district/{district}
Get crimes by district.

### GET /crimes/city/{city}
Get crimes by city.

### POST /crimes
Create a new crime report. (Requires authentication)

**Request Body:**
```json
{
  "latitude": 40.7589,
  "longitude": -73.9851,
  "crimeType": "THEFT",
  "description": "Theft of personal property",
  "severityLevel": 3,
  "occurredAt": "2024-01-15T14:30:00",
  "address": "123 Main St, Downtown",
  "district": "Manhattan",
  "city": "New York"
}
```

### GET /crimes/statistics/type
Get crime type statistics.

**Response:**
```json
[
  ["THEFT", 150],
  ["ASSAULT", 80],
  ["BURGLARY", 60],
  ["ROBBERY", 40]
]
```

### GET /crimes/statistics/district
Get district crime statistics.

## Area Endpoints

### GET /areas
Get all areas with safety scores.

**Response:**
```json
[
  {
    "id": 1,
    "name": "Downtown",
    "centerLatitude": 40.7589,
    "centerLongitude": -73.9851,
    "radiusKm": 2.0,
    "district": "Manhattan",
    "city": "New York",
    "safetyScore": 72.5,
    "crimeDensity": 2.3,
    "lastUpdated": "2024-01-15T16:30:00"
  }
]
```

### GET /areas/{id}
Get a specific area by ID.

### GET /areas/name/{name}
Get area by name.

### GET /areas/safest
Get areas with safety scores above minimum threshold.

**Query Parameters:**
- `minScore` (optional): Minimum safety score (default: 70.0)

### GET /areas/least-safe
Get areas with safety scores below maximum threshold.

**Query Parameters:**
- `maxScore` (optional): Maximum safety score (default: 30.0)

### GET /areas/radius
Get areas within specified radius.

**Query Parameters:**
- `latitude` (required): Center latitude
- `longitude` (required): Center longitude
- `radiusKm` (required): Radius in kilometers

### POST /areas/update-safety-scores
Update safety scores for all areas.

## Citizen Alert Endpoints

### GET /alerts
Get all citizen alerts.

**Response:**
```json
[
  {
    "id": 1,
    "latitude": 40.7589,
    "longitude": -73.9851,
    "alertType": "Suspicious Activity",
    "description": "Group of people acting suspiciously",
    "severityLevel": 3,
    "isVerified": false,
    "verificationCount": 0,
    "reportedAt": "2024-01-15T14:30:00",
    "status": "PENDING",
    "address": "123 Main St, Downtown"
  }
]
```

### GET /alerts/{id}
Get a specific alert by ID.

### GET /alerts/user
Get alerts reported by the current user. (Requires authentication)

### GET /alerts/type/{alertType}
Get alerts by type.

### GET /alerts/verified
Get verified alerts.

### GET /alerts/unverified
Get unverified alerts.

### GET /alerts/status/{status}
Get alerts by status (PENDING, VERIFIED, REJECTED, RESOLVED).

### POST /alerts
Create a new citizen alert. (Requires authentication)

**Request Body:**
```json
{
  "latitude": 40.7589,
  "longitude": -73.9851,
  "alertType": "Suspicious Activity",
  "description": "Group of people acting suspiciously",
  "severityLevel": 3,
  "address": "123 Main St, Downtown"
}
```

### POST /alerts/{id}/verify
Verify a citizen alert. (Admin only)

### POST /alerts/{id}/reject
Reject a citizen alert. (Admin only)

### GET /alerts/statistics/type
Get alert type statistics.

## AI/ML Endpoints

### POST /ai/predict
Predict crime risk for a location.

**Query Parameters:**
- `latitude` (required): Location latitude
- `longitude` (required): Location longitude
- `dateTime` (optional): Date and time for prediction
- `areaName` (optional): Area name

**Response:**
```json
{
  "predictedSeverity": 3,
  "riskScore": 65.5,
  "riskLevel": "HIGH",
  "confidence": 0.78,
  "recommendations": [
    "Avoid this area during night hours",
    "Travel in groups if possible",
    "Stay alert and aware of surroundings"
  ]
}
```

### GET /ai/area-analysis/{areaName}
Get comprehensive safety analysis for an area.

**Response:**
```json
{
  "areaName": "Downtown",
  "safetyScore": 72.5,
  "crimeCount": 15,
  "crimeTypes": {
    "THEFT": 8,
    "ASSAULT": 4,
    "BURGLARY": 3
  },
  "averageSeverity": 2.8,
  "lastUpdated": "2024-01-15T16:30:00"
}
```

### POST /ai/train-model
Train the AI prediction model.

**Response:**
```json
"Model training initiated"
```

## Error Responses

### 400 Bad Request
```json
{
  "error": "Invalid request data",
  "message": "Validation failed",
  "details": ["Field 'latitude' is required"]
}
```

### 401 Unauthorized
```json
{
  "error": "Unauthorized",
  "message": "Invalid or expired token"
}
```

### 403 Forbidden
```json
{
  "error": "Forbidden",
  "message": "Insufficient permissions"
}
```

### 404 Not Found
```json
{
  "error": "Not Found",
  "message": "Resource not found"
}
```

### 500 Internal Server Error
```json
{
  "error": "Internal Server Error",
  "message": "An unexpected error occurred"
}
```

## Rate Limiting

API endpoints are rate-limited to prevent abuse:
- **Authentication endpoints**: 5 requests per minute
- **Data retrieval endpoints**: 100 requests per minute
- **Data modification endpoints**: 20 requests per minute

## CORS Configuration

The API supports Cross-Origin Resource Sharing (CORS) for web applications:
- **Allowed Origins**: All origins (*)
- **Allowed Methods**: GET, POST, PUT, DELETE, OPTIONS
- **Allowed Headers**: All headers
- **Credentials**: Supported

## WebSocket Support

Real-time updates are available via WebSocket connections:
- **Endpoint**: `ws://localhost:8080/ws`
- **Authentication**: JWT token in connection header
- **Events**: Crime updates, alert notifications, safety score changes

## SDK Examples

### JavaScript/Node.js
```javascript
const axios = require('axios');

const api = axios.create({
  baseURL: 'http://localhost:8080/api',
  headers: {
    'Content-Type': 'application/json'
  }
});

// Login
const login = async (username, password) => {
  const response = await api.post('/auth/signin', { username, password });
  return response.data.token;
};

// Get crimes
const getCrimes = async (token) => {
  const response = await api.get('/crimes', {
    headers: { Authorization: `Bearer ${token}` }
  });
  return response.data;
};
```

### Python
```python
import requests

class CrimeMapperAPI:
    def __init__(self, base_url='http://localhost:8080/api'):
        self.base_url = base_url
        self.token = None
    
    def login(self, username, password):
        response = requests.post(f'{self.base_url}/auth/signin', 
                               json={'username': username, 'password': password})
        self.token = response.json()['token']
        return self.token
    
    def get_crimes(self):
        headers = {'Authorization': f'Bearer {self.token}'}
        response = requests.get(f'{self.base_url}/crimes', headers=headers)
        return response.json()
```

## Testing

Use the provided Postman collection or test with curl:

```bash
# Login
curl -X POST http://localhost:8080/api/auth/signin \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}'

# Get crimes (replace TOKEN with actual token)
curl -X GET http://localhost:8080/api/crimes \
  -H "Authorization: Bearer TOKEN"

# Predict crime risk
curl -X POST "http://localhost:8080/api/ai/predict?latitude=40.7589&longitude=-73.9851&areaName=Downtown"
```
