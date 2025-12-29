package com.edwinagv.risk_credit.rules;

import com.edwinagv.risk_credit.dto.domain.RiskLevel;
import com.edwinagv.risk_credit.dto.domain.RuleContext;
import com.edwinagv.risk_credit.dto.domain.RuleOutcome;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class HighRequestVsSalesRule implements RiskRule {

        @Override
        public String getName() {
            return "High Request vs Sales (>8x)";
        }
        @Override
        public Integer getPriority() {
            return 20;
        }

        @Override
        public RuleOutcome evaluate(RuleContext ctx) {
            BigDecimal sales = ctx.getAccounting().getAverageMonthlySales(ctx.getRequestCredit().getCompanyId());
            BigDecimal amount = ctx.getRequestCredit().getRequestedAmount();

            if (sales == null || sales.signum() <= 0) {
                ctx.setCurrentRisk(RiskLevel.HIGH);
                return new RuleOutcome(getName(), true, "Sales unavailable or non-positive; classify HIGH conservatively", RiskLevel.HIGH);
            }

            BigDecimal limit = sales.multiply(BigDecimal.valueOf(8));
            if (amount.compareTo(limit) > 0) {
                ctx.setCurrentRisk(RiskLevel.HIGH);
                return new RuleOutcome(getName(), true, "Requested amount exceeds 8x average monthly sales", RiskLevel.HIGH);
            }

            return new RuleOutcome(getName(), false, "Requested amount within 8x sales threshold", null);
        }

}
