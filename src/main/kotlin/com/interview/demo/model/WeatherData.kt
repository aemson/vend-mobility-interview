package com.interview.demo.model

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "weather_data")
data class WeatherData(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false, length = 100)
    val city: String,

    @Column(nullable = false, precision = 5, scale = 2)
    val temperature: Double,

    @Column(length = 255)
    val description: String? = null,

    @Column
    val humidity: Int? = null,

    @Column(name = "wind_speed", precision = 5, scale = 2)
    val windSpeed: Double? = null,

    @Column(name = "alert_triggered", nullable = false)
    val alertTriggered: Boolean = false,

    @Column(name = "recorded_at", nullable = false)
    val recordedAt: LocalDateTime,

    @Column(name = "created_at", nullable = false)
    val createdAt: LocalDateTime = LocalDateTime.now()
)