package com.edwinagv.risk_credit.rules;

import com.edwinagv.risk_credit.dto.domain.RiskLevel;
import com.edwinagv.risk_credit.dto.domain.RuleContext;
import com.edwinagv.risk_credit.dto.domain.RuleOutcome;
import org.springframework.stereotype.Service;

@Service
public class ActiveDebtRule implements RiskRule {

    @Override
    public String getName() {
        return "Active Debt (>90 days)";
    }

    @Override
    public Integer getPriority() {
        return 10;
    }

    @Override
    public RuleOutcome evaluate(RuleContext ctx) {
        boolean hasOverdue = ctx.getPayments().hasOverdueDebtMoreThan90Days(ctx.getRequestCredit().getCompanyId());
        if (hasOverdue) {
            ctx.setCurrentRisk(RiskLevel.REJECTED);
            return new RuleOutcome(getName(), true, "Overdue debt greater than 90 days detected", RiskLevel.REJECTED);
        }
        return new RuleOutcome(getName(), false, "No overdue debt >90 days", null);
    }


}
