package com.edwinagv.risk_credit.providers;

import lombok.AllArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class RedisLegalVerificationProvider implements LegalVerificationProvider {

    private final RedisTemplate<String, String> redisTemplate;

    @Override
    public Boolean hasOngoingCommercialTrial(String companyId) {
        String val = (String) redisTemplate.opsForHash().get("legal:trial", companyId);
        return val != null && Boolean.parseBoolean(val);
    }
}
