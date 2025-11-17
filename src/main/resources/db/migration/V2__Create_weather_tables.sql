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

-- Create indexes for better performance
CREATE INDEX idx_weather_data_city ON weather_data(city);
CREATE INDEX idx_weather_data_recorded_at ON weather_data(recorded_at);
CREATE INDEX idx_weather_data_city_recorded_at ON weather_data(city, recorded_at);

CREATE INDEX idx_weather_alerts_city ON weather_alerts(city);
CREATE INDEX idx_weather_alerts_triggered_at ON weather_alerts(triggered_at);
CREATE INDEX idx_weather_alerts_city_triggered_at ON weather_alerts(city, triggered_at);