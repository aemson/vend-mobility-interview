package com.interview.demo.repository

import com.interview.demo.model.WeatherData
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.stereotype.Repository
import java.time.LocalDateTime

@Repository
interface WeatherDataRepository : JpaRepository<WeatherData, Long> {

    /**
     * Find the latest weather data for a specific city
     */
    fun findFirstByCityOrderByRecordedAtDesc(city: String): WeatherData?

    /**
     * Find all weather data for a city within a date range
     */
    fun findByCityAndRecordedAtBetweenOrderByRecordedAtDesc(
        city: String,
        startDate: LocalDateTime,
        endDate: LocalDateTime
    ): List<WeatherData>

    /**
     * Find all weather data ordered by recorded time (newest first)
     */
    fun findAllByOrderByRecordedAtDesc(): List<WeatherData>

    /**
     * Custom query to find weather data with alerts
     */
    @Query("SELECT w FROM WeatherData w WHERE w.alertTriggered = true ORDER BY w.recordedAt DESC")
    fun findWeatherDataWithAlerts(): List<WeatherData>
}