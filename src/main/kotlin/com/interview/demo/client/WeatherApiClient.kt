package com.interview.demo.client

import org.springframework.cloud.openfeign.FeignClient
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam

/**
 * Feign Client for OpenWeatherMap API
 *
 * This interface defines the connection to the external weather API.
 * Spring Boot will automatically create an implementation of this interface.
 *
 * TODO: Configure this client to connect to OpenWeatherMap API
 */
@FeignClient(
    name = "weather-api",
    url = "\${weather.api.url:http://api.openweathermap.org/data/2.5}",
    configuration = [WeatherApiClientConfig::class]
)
interface WeatherApiClient {

    /**
     * TODO: Implement this method to fetch weather data from OpenWeatherMap API
     *
     * API Documentation: https://openweathermap.org/current
     * Example URL: http://api.openweathermap.org/data/2.5/weather?q=London&appid=YOUR_API_KEY&units=metric
     *
     * @param city - City name (e.g., "London", "New York")
     * @param apiKey - Your OpenWeatherMap API key
     * @param units - Units for temperature (use "metric" for Celsius)
     * @return WeatherApiResponse containing weather data
     */
    @GetMapping("/weather")
    fun getCurrentWeather(
        @RequestParam("q") city: String,
        @RequestParam("appid") apiKey: String,
        @RequestParam("units") units: String = "metric"
    ): WeatherApiResponse

    /**
     * TODO: You may want to add additional API methods here
     * For example: forecast, historical data, etc.
     */
}

/**
 * TODO: Implement this data class to match OpenWeatherMap API response
 *
 * Example API response structure:
 * {
 *   "main": {
 *     "temp": 15.5,
 *     "humidity": 65
 *   },
 *   "weather": [
 *     {
 *       "main": "Clear",
 *       "description": "clear sky"
 *     }
 *   ],
 *   "wind": {
 *     "speed": 3.2
 *   },
 *   "name": "London"
 * }
 */
data class WeatherApiResponse(
    // TODO: Add properties to match API response structure
    val name: String? = null,
    val main: MainWeather? = null,
    val weather: List<Weather>? = null,
    val wind: Wind? = null
)

data class MainWeather(
    // TODO: Add temperature, humidity, etc.
    val temp: Double? = null,
    val humidity: Int? = null
)

data class Weather(
    // TODO: Add weather description fields
    val main: String? = null,
    val description: String? = null
)

data class Wind(
    // TODO: Add wind speed
    val speed: Double? = null
)