package br.com.programmerhacker.blocklogin.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "rate-limit")
public class RateLimitConfig {

    private int maxAttempts;
    private long blockDurationMinutes;
    private long attemptsMinutes;
}