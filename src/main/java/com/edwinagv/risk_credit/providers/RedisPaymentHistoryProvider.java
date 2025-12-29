package com.edwinagv.risk_credit.providers;

import lombok.AllArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class RedisPaymentHistoryProvider implements PaymentHistoryProvider{

    private final RedisTemplate<String, String> redisTemplate;

    @Override
    public Boolean hasOverdueDebtMoreThan90Days(String companyId) {
        String val = (String) redisTemplate.opsForHash().get("payments:overdue90", companyId);
        return val != null && Boolean.parseBoolean(val);
    }

    @Override
    public Boolean last12PaymentsExcellent(String companyId) {
        String val = (String) redisTemplate.opsForHash().get("payments:excellent12", companyId);
        return val != null && Boolean.parseBoolean(val);
    }
}
