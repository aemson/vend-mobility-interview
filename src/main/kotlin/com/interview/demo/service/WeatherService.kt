package com.interview.demo.service

import com.interview.demo.model.WeatherAlert
import com.interview.demo.model.WeatherData
import com.interview.demo.repository.WeatherAlertRepository
import com.interview.demo.repository.WeatherDataRepository
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

@Service
@Transactional
class WeatherService(
    private val weatherDataRepository: WeatherDataRepository,
    private val weatherAlertRepository: WeatherAlertRepository
) {

    private val logger = LoggerFactory.getLogger(WeatherService::class.java)

    @Value("\${weather.alerts.high-temp-threshold:35.0}")
    private val highTempThreshold: Double = 35.0

    @Value("\${weather.alerts.low-temp-threshold:-10.0}")
    private val lowTempThreshold: Double = -10.0

    /**
     * Save weather data to database
     * This method handles database operations with proper transaction management
     */
    fun saveWeatherData(weatherData: WeatherData): Nothing = TODO()

    /**
     * Save weather alert to database
     */
    fun saveWeatherAlert(weatherAlert: WeatherAlert): Nothing= TODO()

    /**
     * Get the latest weather data for a specific city
     */
    fun getLatestWeatherForCity(city: String): WeatherData? = TODO()

    /**
     * TODO: Implement this method to check if temperature triggers an alert
     *
     * @param temperature - Temperature to check
     * @return true if alert should be triggered
     */

    /**
     * TODO: Implement this method to create weather alert
     *
     * @param city - City name
     * @param temperature - Temperature that triggered alert
     * @param triggeredAt - When alert was triggered
     * @return WeatherAlert object
     */

}