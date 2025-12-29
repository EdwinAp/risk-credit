package com.edwinagv.risk_credit.startup;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

@AllArgsConstructor
@Component
public class StartupComponent {

    private final RedisTemplate<String, String> redisTemplate;

    @PostConstruct
    public void loadData() {
        redisTemplate.opsForHash().put("accounting:sales", "COMP-001", "50000");
        redisTemplate.opsForHash().put("accounting:liabilities", "COMP-001", "100000");
        redisTemplate.opsForHash().put("accounting:assets", "COMP-001", "250000");
        redisTemplate.opsForHash().put("payments:overdue90", "COMP-999", "true");
        redisTemplate.opsForHash().put("payments:excellent12", "COMP-001", "true");
        redisTemplate.opsForHash().put("legal:trial", "COMP-777", "true");

        System.out.println(redisTemplate.opsForHash().get("accounting:sales", "COMP-001"));
        System.out.println("Redis demo data loaded via @PostConstruct");
    }

}
