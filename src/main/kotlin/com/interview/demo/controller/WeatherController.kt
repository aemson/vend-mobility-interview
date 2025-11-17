package com.interview.demo.controller

import org.slf4j.LoggerFactory
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/weather")
class WeatherController {

    private val logger = LoggerFactory.getLogger(WeatherController::class.java)


    @GetMapping("/current/{city}")
    fun getCurrentWeather(@PathVariable city: String): ResponseEntity<Any> = TODO()

}