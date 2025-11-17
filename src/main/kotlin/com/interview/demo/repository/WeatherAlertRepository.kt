package com.interview.demo.repository

import com.interview.demo.model.WeatherAlert
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.time.LocalDateTime

@Repository
interface WeatherAlertRepository : JpaRepository<WeatherAlert, Long> {

    /**
     * Find all alerts for a specific city
     */
    fun findByCityOrderByTriggeredAtDesc(city: String): List<WeatherAlert>

    /**
     * Find alerts within a date range
     */
    fun findByTriggeredAtBetweenOrderByTriggeredAtDesc(
        startDate: LocalDateTime,
        endDate: LocalDateTime
    ): List<WeatherAlert>

    /**
     * Find all alerts ordered by triggered time (newest first)
     */
    fun findAllByOrderByTriggeredAtDesc(): List<WeatherAlert>
}