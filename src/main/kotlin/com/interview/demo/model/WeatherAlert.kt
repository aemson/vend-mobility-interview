package com.interview.demo.model

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "weather_alerts")
data class WeatherAlert(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false, length = 100)
    val city: String,

    @Column(name = "alert_type", nullable = false, length = 50)
    val alertType: String, // 'HIGH_TEMP', 'LOW_TEMP'

    @Column(nullable = false, precision = 5, scale = 2)
    val temperature: Double,

    @Column(nullable = false, length = 500)
    val message: String,

    @Column(name = "triggered_at", nullable = false)
    val triggeredAt: LocalDateTime,

    @Column(name = "created_at", nullable = false)
    val createdAt: LocalDateTime = LocalDateTime.now()
)