package com.interview.demo.config

import org.springframework.context.annotation.Configuration
import org.springframework.scheduling.annotation.EnableScheduling

@Configuration
@EnableScheduling
class SchedulerConfig {
    // This configuration class enables Spring's scheduling functionality
    // The @EnableScheduling annotation allows @Scheduled methods to work
}