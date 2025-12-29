package com.edwinagv.risk_credit.rules;

import com.edwinagv.risk_credit.dto.domain.RiskLevel;
import com.edwinagv.risk_credit.dto.domain.RuleContext;
import com.edwinagv.risk_credit.dto.domain.RuleOutcome;
import org.springframework.stereotype.Service;

@Service
public class ExcellentHistoryRule implements RiskRule {

        @Override
        public String getName() {
            return "Excellent History (12 payments)";
        }
        @Override
        public Integer getPriority() {
            return 50;
        }

        @Override
        public RuleOutcome evaluate(RuleContext ctx) {
            boolean excellent = ctx.getPayments().last12PaymentsExcellent(ctx.getRequestCredit().getCompanyId());
            if (excellent) {
                RiskLevel decreased = ctx.getCurrentRisk().decrease();
                ctx.setCurrentRisk(decreased);
                return new RuleOutcome(getName(), true, "Last 12 payments on time without refinancing; risk decreased by 1 level", decreased);
            }
            return new RuleOutcome(getName(), false, "History not excellent", null);
        }


}
