# Weather Alert System - Take Home Interview Project

Build a real-time weather monitoring and alert system using **Spring Boot**, **Kotlin**, **Kafka**, **Feign Client**, and **PostgreSQL**.

## 🎯 Project Objective

Create a system that:
1. **Fetches weather data** from OpenWeatherMap API using Feign Client
2. **Publishes weather data** to Kafka topics
3. **Consumes data** via scheduler and stores in PostgreSQL
4. **Provides REST APIs** to query weather data and alerts

## 🏗️ Architecture Flow

```
OpenWeatherMap API → Feign Client → Kafka Topic → Scheduled Consumer → PostgreSQL → REST API
```

## 📋 Requirements to Implement

### 1. External API Integration (Feign Client)
- **Create Feign Client** to connect to OpenWeatherMap API
- **API Endpoint**: `http://api.openweathermap.org/data/2.5/weather`
- **Required Parameters**: `q={city}&appid={API_KEY}&units=metric`
- **Cities to Monitor**: Oslo, Stockholm, Warsaw
- **Free API Key**: Sign up at [OpenWeatherMap](https://openweathermap.org/api)

### 2. Kafka Integration
- **Create Producer** to publish weather data to Kafka
- **Topic Name**: `weather.data`
- **Message Format**:
  ```json
  {
    "city": "Oslo",
    "temperature": 15.5,
    "description": "Clear sky",
    "humidity": 65,
    "windSpeed": 3.2,
    "timestamp": "2023-12-01T10:30:00Z",
    "alertTriggered": false
  }
  ```

### 3. Scheduled Weather Fetcher
- **Create @Scheduled service** to fetch weather every **5 minutes**
- **Loop through all monitored cities**
- **Publish each city's data** to Kafka topic
- **Handle API failures** gracefully with retry logic

### 4. Kafka Consumer & Database Persistence
- **Create Kafka Consumer** to process weather messages
- **Transform and validate** incoming data
- **Save to database** using JPA Repository
- **Detect weather alerts** (temperature > 35°C or < -10°C)

### 5. Database Schema Updates
Create additional tables:
```sql
-- Weather data table
CREATE TABLE weather_data (
    id BIGSERIAL PRIMARY KEY,
    city VARCHAR(100) NOT NULL,
    temperature DECIMAL(5,2) NOT NULL,
    description VARCHAR(255),
    humidity INTEGER,
    wind_speed DECIMAL(5,2),
    alert_triggered BOOLEAN DEFAULT FALSE,
    recorded_at TIMESTAMP NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Weather alerts table
CREATE TABLE weather_alerts (
    id BIGSERIAL PRIMARY KEY,
    city VARCHAR(100) NOT NULL,
    alert_type VARCHAR(50) NOT NULL, -- 'HIGH_TEMP', 'LOW_TEMP'
    temperature DECIMAL(5,2) NOT NULL,
    message VARCHAR(500) NOT NULL,
    triggered_at TIMESTAMP NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

### 6. REST API Endpoint
Implement the following endpoint:

```kotlin
GET /api/weather/current/{city}          // Latest weather data for a city
```

**Response Format:**
```json
{
    "city": "Oslo",
    "temperature": 15.5,
    "description": "Clear sky",
    "humidity": 65,
    "windSpeed": 3.2,
    "alertTriggered": false,
    "timestamp": "2023-12-01T10:30:00Z"
}
```

### 7. Bonus Features (Optional)
- **Health checks** for external API connectivity
- **Metrics** for API calls and processing times
- **WebSocket notifications** for real-time alerts
- **Docker containerization** of the application
- **Unit and integration tests**

## 🚀 Getting Started

### Prerequisites
- **Java 17+**
- **Docker & Docker Compose**
- **OpenWeatherMap API Key** (free at [openweathermap.org](https://openweathermap.org/api))

### Setup Instructions

1. **Clone and setup project:**
   ```bash
   cd interview-project
   ```

2. **Get OpenWeatherMap API Key:**
   - Sign up at https://openweathermap.org/api
   - Get your free API key
   - Add to `application.yml`:
   ```yaml
   weather:
     api:
       key: "YOUR_API_KEY_HERE"
       url: "http://api.openweathermap.org/data/2.5/weather"
   ```

3. **Start infrastructure:**
   ```bash
   docker-compose up -d
   ```

   This starts:
   - **Kafka** (localhost:9092)
   - **PostgreSQL** (localhost:5432)
   - **Zookeeper** (localhost:2181)

4. **Verify infrastructure:**
   ```bash
   # Check if Kafka is ready
   docker exec interview-project-kafka-1 kafka-topics --list --bootstrap-server localhost:9092

   # Check PostgreSQL connection
   docker exec interview-project-postgres-1 pg_isready -U interview_user -d interview_db
   ```

5. **Run the application:**

   If you have the Gradle wrapper:
   ```bash
   ./gradlew bootRun
   ```

   Or if you have Gradle installed:
   ```bash
   gradle bootRun
   ```

   Or using IDE: Import as Gradle project and run `InterviewDemoApplication.kt`

6. **Test the APIs:**
   ```bash
   # Test your implemented endpoint
   curl http://localhost:8080/api/weather/current/Oslo
   ```

## 📊 Infrastructure Details

- **Kafka**: localhost:9092
- **PostgreSQL**: localhost:5433
  - Database: `interview_db`
  - User: `interview_user`
  - Password: `interview_pass`
- **Application**: localhost:8080

## 🔍 Monitoring & Debugging

### Kafka Commands
```bash
# List topics
docker exec interview-project-kafka-1 kafka-topics --list --bootstrap-server localhost:9092

# View messages in weather.data topic
docker exec interview-project-kafka-1 kafka-console-consumer \
  --topic weather.data --from-beginning --bootstrap-server localhost:9092

# Create topic manually (if needed)
docker exec interview-project-kafka-1 kafka-topics \
  --create --topic weather.data --bootstrap-server localhost:9092 --partitions 3 --replication-factor 1
```

### Database Commands
```bash
# Connect to PostgreSQL
docker exec -it interview-project-postgres-1 psql -U interview_user -d interview_db

# View weather data
SELECT * FROM weather_data ORDER BY created_at DESC LIMIT 10;

# View alerts
SELECT * FROM weather_alerts ORDER BY triggered_at DESC;
```

### Application Logs
```bash
# Follow application logs
./gradlew bootRun | grep -E "(ERROR|WARN|Weather|Kafka)"
```

## 🎯 Success Criteria

Your implementation can demonstrate the following:

### ✅ **Core Functionality**
- [ ] Feign client successfully calling OpenWeatherMap API
- [ ] Weather data published to Kafka every 5 minutes
- [ ] Kafka consumer processing and storing data in PostgreSQL
- [ ] REST API returning latest weather data from database
- [ ] Alert detection and storage working properly

### ✅ **Code Quality**
- [ ] Clean Kotlin code following Spring Boot best practices
- [ ] Proper error handling and logging
- [ ] Configuration management (externalized properties)
- [ ] Meaningful commit messages and code organization

### ✅ **Technical Skills**
- [ ] Correct usage of Spring annotations (@Service, @RestController, etc.)
- [ ] Proper Kafka producer/consumer configuration
- [ ] JPA entity relationships and repository patterns
- [ ] Feign client configuration and error handling

## 🛑 Stopping the Environment

```bash
# Stop application (Ctrl+C)

# Stop infrastructure
docker-compose down

# Remove volumes (if you want to reset data)
docker-compose down -v
```

## 📝 Submission Guidelines

1. **Create a branch**
2. **Implement core requirements**
3. **Add brief comments explaining complex logic**
4. **Include any additional setup steps in this README**
5. **Test your endpoints** and ensure they work
6. **Commit your code** with meaningful messages
7. **Can delete any of the todos in code once implemented**


Good luck! 🚀
