package com.interview.demo.service

import com.fasterxml.jackson.databind.ObjectMapper
import org.slf4j.LoggerFactory
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.kafka.support.SendResult
import org.springframework.stereotype.Service
import java.util.concurrent.CompletableFuture

@Service
class WeatherKafkaProducer(
    private val kafkaTemplate: KafkaTemplate<String, String>,
    private val objectMapper: ObjectMapper
) {

    private val logger = LoggerFactory.getLogger(WeatherKafkaProducer::class.java)

    companion object {
        const val WEATHER_TOPIC = "weather.data"
    }

    /**
     * Publishes weather data to Kafka topic
     * @param weatherData - Weather data object to publish
     */
    fun publishWeatherData(weatherData: Any) {
        try {
            val message = objectMapper.writeValueAsString(weatherData)
            val future: CompletableFuture<SendResult<String, String>> =
                kafkaTemplate.send(WEATHER_TOPIC, message)

            future.whenComplete { result, exception ->
                if (exception == null) {
                    logger.info("Successfully published weather data to Kafka: {}",
                        result?.recordMetadata?.topic())
                } else {
                    logger.error("Failed to publish weather data to Kafka", exception)
                }
            }
        } catch (e: Exception) {
            logger.error("Error serializing weather data", e)
        }
    }

    /**
     * TODO: Implement this method to publish weather data for a specific city
     * This method should be called by the scheduler service
     *
     * @param city - City name
     * @param temperature - Temperature in Celsius
     * @param description - Weather description
     * @param humidity - Humidity percentage
     * @param windSpeed - Wind speed
     * @param alertTriggered - Whether alert was triggered
     */
    fun publishWeatherDataForCity(
        city: String,
        temperature: Double,
        description: String,
        humidity: Int,
        windSpeed: Double,
        alertTriggered: Boolean
    ) {
        // TODO: Create weather data object and call publishWeatherData()
        logger.info("TODO: Implement publishWeatherDataForCity for city: {}", city)
    }
}