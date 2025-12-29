package com.edwinagv.risk_credit.rules;

import com.edwinagv.risk_credit.dto.domain.RiskLevel;
import com.edwinagv.risk_credit.dto.domain.RuleContext;
import com.edwinagv.risk_credit.dto.domain.RuleOutcome;
import org.springframework.stereotype.Service;

@Service
public class OpenLegalCaseRule implements RiskRule {

        @Override
        public String getName() {
            return "Open Legal Case";
        }
        @Override
        public Integer getPriority() {
            return 40;
        }

        @Override
        public RuleOutcome evaluate(RuleContext ctx) {
            boolean hasTrial = ctx.getLegal().hasOngoingCommercialTrial(ctx.getRequestCredit().getCompanyId());
            if (hasTrial) {
                ctx.setCurrentRisk(RiskLevel.HIGH);
                return new RuleOutcome(getName(), true, "Ongoing commercial trial; risk set to HIGH automatically", RiskLevel.HIGH);
            }
            return new RuleOutcome(getName(), false, "No ongoing commercial trial", null);
        }


}
