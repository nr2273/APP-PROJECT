# CrimeMapper Database Entity Relationship Diagram

## Entity Relationship Diagram

```
┌─────────────────────────────────────────────────────────────────┐
│                        USERS TABLE                             │
├─────────────────────────────────────────────────────────────────┤
│ PK │ id              │ BIGINT AUTO_INCREMENT                   │
│    │ username        │ VARCHAR(50) UNIQUE NOT NULL             │
│    │ email           │ VARCHAR(100) UNIQUE NOT NULL            │
│    │ password        │ VARCHAR(120) NOT NULL                   │
│    │ role            │ ENUM('USER', 'ADMIN') NOT NULL          │
│    │ first_name      │ VARCHAR(50)                             │
│    │ last_name       │ VARCHAR(50)                             │
│    │ phone_number    │ VARCHAR(20)                             │
│    │ is_active       │ BOOLEAN DEFAULT TRUE                    │
│    │ created_at      │ TIMESTAMP DEFAULT CURRENT_TIMESTAMP     │
│    │ updated_at      │ TIMESTAMP DEFAULT CURRENT_TIMESTAMP     │
└─────────────────────────────────────────────────────────────────┘
                                    │
                                    │ 1:N
                                    ▼
┌─────────────────────────────────────────────────────────────────┐
│                        CRIMES TABLE                            │
├─────────────────────────────────────────────────────────────────┤
│ PK │ id              │ BIGINT AUTO_INCREMENT                   │
│ FK │ reported_by     │ BIGINT REFERENCES users(id)             │
│    │ latitude        │ DOUBLE NOT NULL                         │
│    │ longitude       │ DOUBLE NOT NULL                         │
│    │ crime_type      │ VARCHAR(100) NOT NULL                   │
│    │ description     │ VARCHAR(500)                            │
│    │ severity_level  │ INTEGER (1-5)                           │
│    │ occurred_at     │ TIMESTAMP                               │
│    │ reported_at     │ TIMESTAMP DEFAULT CURRENT_TIMESTAMP     │
│    │ address         │ VARCHAR(200)                            │
│    │ district        │ VARCHAR(100)                            │
│    │ city            │ VARCHAR(100)                            │
│    │ is_verified     │ BOOLEAN DEFAULT FALSE                   │
│    │ created_at      │ TIMESTAMP DEFAULT CURRENT_TIMESTAMP     │
│    │ updated_at      │ TIMESTAMP DEFAULT CURRENT_TIMESTAMP     │
└─────────────────────────────────────────────────────────────────┘
                                    │
                                    │ N:1
                                    ▼
┌─────────────────────────────────────────────────────────────────┐
│                        AREAS TABLE                             │
├─────────────────────────────────────────────────────────────────┤
│ PK │ id              │ BIGINT AUTO_INCREMENT                   │
│    │ name            │ VARCHAR(100) NOT NULL                   │
│    │ center_latitude │ DOUBLE NOT NULL                         │
│    │ center_longitude│ DOUBLE NOT NULL                         │
│    │ radius_km       │ DOUBLE                                  │
│    │ district        │ VARCHAR(100)                            │
│    │ city            │ VARCHAR(100)                            │
│    │ safety_score    │ DOUBLE (0-100)                          │
│    │ crime_density   │ DOUBLE                                  │
│    │ last_updated    │ TIMESTAMP DEFAULT CURRENT_TIMESTAMP     │
│    │ created_at      │ TIMESTAMP DEFAULT CURRENT_TIMESTAMP     │
└─────────────────────────────────────────────────────────────────┘
                                    │
                                    │ 1:N
                                    ▼
┌─────────────────────────────────────────────────────────────────┐
│                    CITIZEN_ALERTS TABLE                        │
├─────────────────────────────────────────────────────────────────┤
│ PK │ id              │ BIGINT AUTO_INCREMENT                   │
│ FK │ user_id         │ BIGINT REFERENCES users(id) NOT NULL    │
│ FK │ area_id         │ BIGINT REFERENCES areas(id)             │
│    │ latitude        │ DOUBLE NOT NULL                         │
│    │ longitude       │ DOUBLE NOT NULL                         │
│    │ alert_type      │ VARCHAR(100) NOT NULL                   │
│    │ description     │ VARCHAR(500)                            │
│    │ severity_level  │ INTEGER (1-5)                           │
│    │ is_verified     │ BOOLEAN DEFAULT FALSE                   │
│    │ verification_count│ INTEGER DEFAULT 0                     │
│    │ reported_at     │ TIMESTAMP DEFAULT CURRENT_TIMESTAMP     │
│    │ verified_at     │ TIMESTAMP                               │
│    │ address         │ VARCHAR(200)                            │
│    │ status          │ ENUM('PENDING','VERIFIED','REJECTED',   │
│    │                 │     'RESOLVED') DEFAULT 'PENDING'       │
└─────────────────────────────────────────────────────────────────┘
                                    │
                                    │ 1:N
                                    ▼
┌─────────────────────────────────────────────────────────────────┐
│                ALERT_VERIFICATIONS TABLE                       │
├─────────────────────────────────────────────────────────────────┤
│ PK │ id              │ BIGINT AUTO_INCREMENT                   │
│ FK │ alert_id        │ BIGINT REFERENCES citizen_alerts(id)    │
│    │                 │     NOT NULL                            │
│ FK │ user_id         │ BIGINT REFERENCES users(id) NOT NULL    │
│    │ is_confirmed    │ BOOLEAN                                 │
│    │ verification_notes│ VARCHAR(500)                          │
│    │ verified_at     │ TIMESTAMP DEFAULT CURRENT_TIMESTAMP     │
└─────────────────────────────────────────────────────────────────┘
```

## Entity Descriptions

### Users Table
**Purpose**: Stores user account information and authentication data.

**Key Features**:
- Unique username and email constraints
- Role-based access control (USER/ADMIN)
- Password encryption using BCrypt
- Soft delete capability with is_active flag
- Audit trail with created_at and updated_at timestamps

**Relationships**:
- One-to-Many with Crimes (reported_by)
- One-to-Many with CitizenAlerts (user_id)
- One-to-Many with AlertVerifications (user_id)

### Crimes Table
**Purpose**: Stores crime incident records with geographic and temporal data.

**Key Features**:
- Geographic coordinates (latitude/longitude)
- Crime classification and severity levels
- Temporal data (occurred_at, reported_at)
- Verification status for data quality
- Address and administrative area information

**Relationships**:
- Many-to-One with Users (reported_by)
- Many-to-One with Areas (implicit via geographic coordinates)

### Areas Table
**Purpose**: Defines geographic areas with calculated safety metrics.

**Key Features**:
- Center point coordinates and radius definition
- Calculated safety scores (0-100 scale)
- Crime density metrics
- Administrative area information
- Real-time safety score updates

**Relationships**:
- One-to-Many with CitizenAlerts (area_id)
- One-to-Many with Crimes (implicit geographic relationship)

### CitizenAlerts Table
**Purpose**: Community-reported incidents and safety concerns.

**Key Features**:
- Geographic location data
- Alert classification and severity
- Verification workflow with status tracking
- Community verification count
- Temporal tracking (reported_at, verified_at)

**Relationships**:
- Many-to-One with Users (user_id)
- Many-to-One with Areas (area_id)
- One-to-Many with AlertVerifications (alert_id)

### AlertVerifications Table
**Purpose**: Tracks community verification of citizen alerts.

**Key Features**:
- User verification tracking
- Confirmation status and notes
- Audit trail for verification process
- Support for multiple verifications per alert

**Relationships**:
- Many-to-One with CitizenAlerts (alert_id)
- Many-to-One with Users (user_id)

## Indexes and Constraints

### Primary Keys
- All tables use BIGINT AUTO_INCREMENT primary keys
- Optimized for high-volume data insertion

### Foreign Key Constraints
- Enforce referential integrity
- Cascade delete policies for data consistency
- Indexed foreign keys for query performance

### Unique Constraints
- Users.username: Unique username constraint
- Users.email: Unique email constraint

### Spatial Indexes
- Crimes table: Spatial index on (latitude, longitude)
- Areas table: Spatial index on (center_latitude, center_longitude)
- CitizenAlerts table: Spatial index on (latitude, longitude)

### Composite Indexes
- Crimes table: (crime_type, occurred_at) for type-based temporal queries
- Crimes table: (district, occurred_at) for district-based temporal queries
- CitizenAlerts table: (status, reported_at) for status-based queries

## Data Types and Constraints

### Geographic Data
- **Coordinates**: DOUBLE precision for accurate location data
- **Radius**: DOUBLE for area boundary calculations
- **Address**: VARCHAR(200) for human-readable locations

### Temporal Data
- **Timestamps**: TIMESTAMP with automatic timezone handling
- **Date Ranges**: Support for historical data analysis
- **Audit Trails**: Created and updated timestamps on all entities

### Text Data
- **Descriptions**: VARCHAR(500) for detailed incident descriptions
- **Names**: VARCHAR(100) for area and user names
- **Types**: VARCHAR(100) for crime and alert classifications

### Numeric Data
- **Severity Levels**: INTEGER with 1-5 scale constraints
- **Safety Scores**: DOUBLE with 0-100 scale constraints
- **Verification Counts**: INTEGER for community verification tracking

## Sample Data

### Users Sample Data
```sql
INSERT INTO users (username, email, password, role, first_name, last_name) VALUES
('admin', 'admin@crimemapper.com', '$2a$10$...', 'ADMIN', 'Admin', 'User'),
('john_doe', 'john@example.com', '$2a$10$...', 'USER', 'John', 'Doe'),
('jane_smith', 'jane@example.com', '$2a$10$...', 'USER', 'Jane', 'Smith');
```

### Areas Sample Data
```sql
INSERT INTO areas (name, center_latitude, center_longitude, radius_km, district, city, safety_score) VALUES
('Downtown', 40.7589, -73.9851, 2.0, 'Manhattan', 'New York', 72.5),
('Central Park', 40.7829, -73.9654, 3.5, 'Manhattan', 'New York', 85.2),
('Brooklyn Heights', 40.6962, -73.9969, 1.5, 'Brooklyn', 'New York', 68.7);
```

### Crimes Sample Data
```sql
INSERT INTO crimes (latitude, longitude, crime_type, description, severity_level, occurred_at, address, district, city, reported_by) VALUES
(40.7589, -73.9851, 'THEFT', 'Theft of personal property', 3, '2024-01-15 14:30:00', '123 Main St, Downtown', 'Manhattan', 'New York', 1),
(40.7829, -73.9654, 'ASSAULT', 'Physical assault incident', 4, '2024-01-15 15:10:00', '456 Oak Ave, Central Park', 'Manhattan', 'New York', 2);
```

## Query Examples

### Geographic Queries
```sql
-- Find crimes within 2km radius
SELECT * FROM crimes 
WHERE 6371 * acos(cos(radians(40.7589)) * cos(radians(latitude)) * 
      cos(radians(longitude) - radians(-73.9851)) + 
      sin(radians(40.7589)) * sin(radians(latitude))) <= 2.0;

-- Find areas with safety scores above 70
SELECT * FROM areas WHERE safety_score >= 70.0 ORDER BY safety_score DESC;
```

### Temporal Queries
```sql
-- Find crimes in the last 30 days
SELECT * FROM crimes 
WHERE occurred_at >= DATE_SUB(NOW(), INTERVAL 30 DAY);

-- Find alerts by status
SELECT * FROM citizen_alerts WHERE status = 'PENDING';
```

### Statistical Queries
```sql
-- Crime type statistics
SELECT crime_type, COUNT(*) as count 
FROM crimes 
GROUP BY crime_type 
ORDER BY count DESC;

-- District safety analysis
SELECT district, AVG(safety_score) as avg_safety, COUNT(*) as area_count
FROM areas 
GROUP BY district 
ORDER BY avg_safety DESC;
```

## Performance Optimization

### Query Optimization
- **Spatial Indexes**: Fast geographic queries
- **Composite Indexes**: Optimized multi-column queries
- **Covering Indexes**: Reduced I/O for common queries

### Data Partitioning
- **Temporal Partitioning**: Partition crimes by month/year
- **Geographic Partitioning**: Partition by city/district
- **Hash Partitioning**: Distribute load across partitions

### Caching Strategy
- **Area Safety Scores**: Cache for 5 minutes
- **Crime Statistics**: Cache for 1 hour
- **User Sessions**: JWT tokens with expiration

## Backup and Recovery

### Backup Strategy
- **Full Backups**: Daily full database backups
- **Incremental Backups**: Hourly incremental backups
- **Point-in-Time Recovery**: Transaction log backups

### Data Retention
- **Crime Data**: 7 years retention
- **Alert Data**: 2 years retention
- **User Data**: Permanent retention with anonymization option

## Security Considerations

### Data Protection
- **Password Encryption**: BCrypt with salt
- **PII Protection**: Minimal personal information storage
- **Audit Logging**: All data modifications logged

### Access Control
- **Role-Based Access**: USER/ADMIN role separation
- **API Authentication**: JWT token-based authentication
- **Database Security**: Encrypted connections and access controls
