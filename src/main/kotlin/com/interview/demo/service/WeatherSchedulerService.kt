package com.interview.demo.service

import com.interview.demo.client.WeatherApiClient
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Service

@Service
class WeatherSchedulerService(
    private val weatherApiClient: WeatherApiClient,
    private val weatherKafkaProducer: WeatherKafkaProducer
) {

    private val logger = LoggerFactory.getLogger(WeatherSchedulerService::class.java)

    @Value("\${weather.api.key}")
    private lateinit var apiKey: String

    @Value("\${weather.api.cities}")
    private lateinit var cities: String

    /**
     * Scheduled method that fetches weather data every 5 minutes
     * This method is automatically called by Spring's scheduler
     *
     * Cron expression: "0 * // 5 * * * *" means:
     * - 0 seconds
     * - every 5 minutes
     * - every hour
     * - every day
     * - every month
     * - every day of week
     */
    @Scheduled(cron = "0 */5 * * * *") // Every 5 minutes
    fun fetchWeatherDataForAllCities() {
        logger.info("Starting scheduled weather data fetch for all cities")

        try {
            val cityList = cities.split(",").map { it.trim() }
            logger.info("Fetching weather data for cities: {}", cityList)

            cityList.forEach { city ->
                fetchAndPublishWeatherData(city)
            }

            logger.info("Completed weather data fetch for all cities")

        } catch (e: Exception) {
            logger.error("Error during scheduled weather data fetch", e)
        }
    }

    /**
     * TODO: Implement this method to fetch weather data for a specific city
     *
     * Steps to implement:
     * 1. Call weatherApiClient.getCurrentWeather() with city name and API key
     * 2. Transform the API response to your internal data format
     * 3. Publish the data to Kafka using weatherKafkaProducer
     * 4. Handle any API errors gracefully (network issues, invalid city, etc.)
     *
     * @param city - Name of the city to fetch weather data for
     */
    private fun fetchAndPublishWeatherData(city: String) {
        try {
            logger.info("Fetching weather data for city: {}", city)

            // TODO: Call external API using Feign client
            // val apiResponse = weatherApiClient.getCurrentWeather(city, apiKey)

            // TODO: Transform API response to internal format
            // val weatherData = transformApiResponse(apiResponse, city)

            // TODO: Publish to Kafka
            // weatherKafkaProducer.publishWeatherData(weatherData)

            logger.info("TODO: Implement weather data fetch and publish for city: {}", city)

        } catch (e: Exception) {
            logger.error("Error fetching weather data for city: {}", city, e)
            // TODO: Implement retry logic or error notification
        }
    }

    /**
     * TODO: Implement this method to transform API response to internal format
     *
     * @param apiResponse - Response from OpenWeatherMap API
     * @param city - City name
     * @return Map containing transformed weather data ready for Kafka
     */
    private fun transformApiResponse(apiResponse: Any, city: String): Map<String, Any> {
        // TODO: Extract data from API response and create standardized format
        // Example transformation:
        // return mapOf(
        //     "city" to city,
        //     "temperature" to apiResponse.main?.temp,
        //     "description" to apiResponse.weather?.firstOrNull()?.description,
        //     "humidity" to apiResponse.main?.humidity,
        //     "windSpeed" to apiResponse.wind?.speed,
        //     "timestamp" to LocalDateTime.now(),
        //     "alertTriggered" to false  // Will be determined later by consumer
        // )

        logger.info("TODO: Implement API response transformation for city: {}", city)
        return mapOf("city" to city, "status" to "not_implemented")
    }

    /**
     * Manual trigger for testing purposes
     * This endpoint can be called manually during development
     */
    fun triggerManualFetch() {
        logger.info("Manual weather data fetch triggered")
        fetchWeatherDataForAllCities()
    }
}