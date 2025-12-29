package com.edwinagv.risk_credit.providers;

import lombok.AllArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Objects;

@AllArgsConstructor
@Service
public class RedisAccountingDataProvider implements AccountingDataProvider {

    private final RedisTemplate<String, String> redisTemplate;

    @Override
    public BigDecimal getAverageMonthlySales(String companyId) {
        var temp = redisTemplate.opsForHash().get("accounting:sales", companyId);

        if (Objects.isNull(temp)) {
            return null;
        }
        return new BigDecimal(temp.toString());
    }

    @Override
    public BigDecimal getLiabilities(String companyId) {
        String val = (String) redisTemplate.opsForHash().get("accounting:liabilities", companyId);
        return val != null ? new BigDecimal(val) : BigDecimal.ZERO;
    }

    @Override
    public BigDecimal getAssets(String companyId) {
        String val = (String) redisTemplate.opsForHash().get("accounting:assets", companyId);
        return val != null ? new BigDecimal(val) : BigDecimal.ZERO;
    }

}
