package com.interview.demo.service

import com.fasterxml.jackson.databind.ObjectMapper
import org.slf4j.LoggerFactory
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.kafka.support.Acknowledgment
import org.springframework.kafka.support.KafkaHeaders
import org.springframework.messaging.handler.annotation.Header
import org.springframework.messaging.handler.annotation.Payload
import org.springframework.stereotype.Service

@Service
class WeatherKafkaConsumer(
    private val objectMapper: ObjectMapper
    // TODO: Uncomment the line below when WeatherService is fully implemented
    // private val weatherService: WeatherService
) {

    private val logger = LoggerFactory.getLogger(WeatherKafkaConsumer::class.java)

    /**
     * Consumes weather data from Kafka and processes it
     * This method is automatically called when messages arrive on the weather.data topic
     */
    @KafkaListener(topics = ["weather.data"], groupId = "interview-demo-group")
    fun consumeWeatherData(
        @Payload message: String,
        @Header(KafkaHeaders.RECEIVED_TOPIC) topic: String,
        @Header(KafkaHeaders.RECEIVED_PARTITION) partition: Int,
        @Header(KafkaHeaders.OFFSET) offset: Long,
        acknowledgment: Acknowledgment
    ) {
        try {
            logger.info("Received weather data from topic: {}, partition: {}, offset: {}",
                topic, partition, offset)
            logger.debug("Message content: {}", message)

            // TODO: Implement weather data processing
            processWeatherMessage(message)

            // Manually acknowledge the message after successful processing
            acknowledgment.acknowledge()
            logger.info("Successfully processed and acknowledged weather message")

        } catch (e: Exception) {
            logger.error("Error processing weather message: {}", message, e)
            // TODO: Implement error handling strategy (retry, dead letter queue, etc.)
        }
    }

    /**
     * TODO: Implement this method to process the weather message
     *
     * Steps to implement:
     * 1. Parse the JSON message to extract weather data
     * 2. Check if temperature triggers any alerts (> 35°C or < -10°C)
     * 3. Save weather data to database using weatherService
     * 4. If alert triggered, save alert to database
     *
     * @param message - JSON string containing weather data
     */
    private fun processWeatherMessage(message: String) {
        try {
            // TODO: Parse JSON message to weather data object
            // Example:
            // val weatherData = objectMapper.readValue(message, WeatherData::class.java)

            // TODO: Check for alert conditions
            // val isAlert = checkAlertConditions(weatherData.temperature)

            // TODO: Save to database
            // weatherService.saveWeatherData(weatherData, isAlert)

            logger.info("TODO: Implement weather message processing for: {}", message)

        } catch (e: Exception) {
            logger.error("Error parsing weather message", e)
            throw e
        }
    }

    /**
     * TODO: Implement alert checking logic
     * @param temperature - Temperature to check
     * @return true if alert conditions are met
     */
    private fun checkAlertConditions(temperature: Double): Boolean {
        // TODO: Implement alert logic based on configuration
        // return temperature > highTempThreshold || temperature < lowTempThreshold
        return false
    }
}