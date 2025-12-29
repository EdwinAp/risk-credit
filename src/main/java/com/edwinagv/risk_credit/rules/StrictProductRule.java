package com.edwinagv.risk_credit.rules;

import com.edwinagv.risk_credit.dto.domain.FinancialProduct;
import com.edwinagv.risk_credit.dto.domain.RiskLevel;
import com.edwinagv.risk_credit.dto.domain.RuleContext;
import com.edwinagv.risk_credit.dto.domain.RuleOutcome;
import org.springframework.stereotype.Service;

@Service
public class StrictProductRule implements RiskRule {

    @Override
    public String getName() {
        return "Strict Product (Leasing)";
    }
    @Override
    public Integer getPriority() {
        return 60;
    }

    @Override
    public RuleOutcome evaluate(RuleContext ctx) {
        if (ctx.getRequestCredit().getFinancialProduct() == FinancialProduct.FINANCIAL_LEASE) {
            RiskLevel increased = ctx.getCurrentRisk().increase();
            ctx.setCurrentRisk(increased);
            return new RuleOutcome(getName(), true, "FINANCIAL_LEASING product; risk increased by 1 level", increased);
        }
        return new RuleOutcome(getName(), false, "Non-strict product", null);
    }



}
