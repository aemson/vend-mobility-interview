package com.interview.demo

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.cloud.openfeign.EnableFeignClients
import org.springframework.kafka.annotation.EnableKafka

@SpringBootApplication
@EnableFeignClients
@EnableKafka
class InterviewDemoApplication

fun main(args: Array<String>) {
    runApplication<InterviewDemoApplication>(*args)
}