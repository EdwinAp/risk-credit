package com.edwinagv.risk_credit.rules;

import com.edwinagv.risk_credit.dto.domain.RiskLevel;
import com.edwinagv.risk_credit.dto.domain.RuleContext;
import com.edwinagv.risk_credit.dto.domain.RuleOutcome;
import org.springframework.stereotype.Service;

import java.time.Period;

@Service
public class NewCompanyRule implements RiskRule {

        @Override
        public String getName() {
            return "New Company (<18 months)";
        }
        @Override
        public Integer getPriority() {
            return 30;
        }

        @Override
        public RuleOutcome evaluate(RuleContext ctx) {
            if (ctx.getRequestCredit().getIncorporationDate() == null) {
                if (ctx.getCurrentRisk().ordinal() < RiskLevel.MEDIUM.ordinal()) {
                    ctx.setCurrentRisk(RiskLevel.MEDIUM);
                }
                return new RuleOutcome(getName(), true, "Unknown incorporation date; minimum MEDIUM", RiskLevel.MEDIUM);
            }

            Period p = Period.between(ctx.getRequestCredit().getIncorporationDate(), ctx.getRequestCredit().getRequestDate());
            int months = p.getYears() * 12 + p.getMonths();
            if (months < 18) {
                if (ctx.getCurrentRisk().ordinal() < RiskLevel.MEDIUM.ordinal()) {
                    ctx.setCurrentRisk(RiskLevel.MEDIUM);
                }
                return new RuleOutcome(getName(), true, "Company age < 18 months; minimum risk MEDIUM", RiskLevel.MEDIUM);
            }
            return new RuleOutcome(getName(), false, "Company age >= 18 months", null);
        }


}
