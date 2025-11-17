package com.interview.demo.client

import feign.Logger
import feign.Request
import feign.RequestInterceptor
import org.slf4j.LoggerFactory
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import java.util.concurrent.TimeUnit

/**
 * Configuration for Weather API Feign Client
 * This class handles connection settings, timeouts, and logging for the external API calls
 */
@Configuration
class WeatherApiClientConfig {

    private val logger = LoggerFactory.getLogger(WeatherApiClientConfig::class.java)

    /**
     * Configure timeout settings for API calls
     * These settings help handle slow or unresponsive external APIs
     */
    @Bean
    fun feignRequestOptions(): Request.Options {
        return Request.Options(
            /* connectTimeout */ 10, TimeUnit.SECONDS,
            /* readTimeout */ 30, TimeUnit.SECONDS,
            /* followRedirects */ true
        )
    }

    /**
     * Configure logging level for Feign client
     * This helps with debugging API calls during development
     */
    @Bean
    fun feignLoggerLevel(): Logger.Level {
        return Logger.Level.BASIC  // Change to FULL for detailed debugging
    }

    /**
     * TODO: Optional - Add request interceptor for common headers or authentication
     *
     * You can use this to add common headers like User-Agent, or to log all requests
     */
    @Bean
    fun requestInterceptor(): RequestInterceptor {
        return RequestInterceptor { template ->
            // TODO: Add any common headers here if needed
            template.header("User-Agent", "Weather-Interview-Demo/1.0")

            // Log the outgoing request
            logger.debug("Feign request: {} {}", template.method(), template.url())
        }
    }
}