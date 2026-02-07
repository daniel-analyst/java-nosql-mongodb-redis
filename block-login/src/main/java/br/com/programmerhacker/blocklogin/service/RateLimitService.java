package br.com.programmerhacker.blocklogin.service;

import br.com.programmerhacker.blocklogin.config.RateLimitConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class RateLimitService {

    private final StringRedisTemplate stringRedisTemplate;
    private final RateLimitConfig rateLimitConfig;

    public boolean isBlocked(String email) {
        return this.stringRedisTemplate.hasKey(this.blockKey(email));
    }

    public long getRemainingBlockTimeMinutes(String email) {
        Long ttl = this.stringRedisTemplate.getExpire(this.blockKey(email), TimeUnit.MINUTES);
        return ttl > 0 ? ttl : 0;
    }

    public int incrementAttempts(String email) {
        String key = this.attemptsKey(email);
        Long attempts = this.stringRedisTemplate.opsForValue().increment(key);
        if (attempts != null && attempts == 1) {
            this.stringRedisTemplate.expire(key, this.rateLimitConfig.getAttemptsMinutes(), TimeUnit.MINUTES);
        }

        return attempts.intValue();
    }

    public void blockUser(String email) {
        this.stringRedisTemplate.opsForValue().set(this.blockKey(email), "blocked",
                this.rateLimitConfig.getBlockDurationMinutes(), TimeUnit.MINUTES);
    }

    public void clearAttempts(String email) {
        this.stringRedisTemplate.delete(this.attemptsKey(email));
    }

    public int getMaxAttempts() {
        return this.rateLimitConfig.getMaxAttempts();
    }

    public long getBlockDurationMinutes() {
        return this.rateLimitConfig.getBlockDurationMinutes();
    }

    private String attemptsKey(String email) {
        return "login:attempts:" + email;
    }

    private String blockKey(String email) {
        return "login:blocked:" + email;
    }
}