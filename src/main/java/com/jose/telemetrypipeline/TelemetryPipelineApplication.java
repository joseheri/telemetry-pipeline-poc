package com.jose.telemetrypipeline;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class TelemetryPipelineApplication {

	public static void main(String[] args) {
		SpringApplication.run(TelemetryPipelineApplication.class, args);
	}

}
