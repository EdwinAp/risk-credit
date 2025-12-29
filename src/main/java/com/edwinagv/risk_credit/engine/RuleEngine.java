package com.edwinagv.risk_credit.engine;

import com.edwinagv.risk_credit.dto.RequestCredit;
import com.edwinagv.risk_credit.dto.domain.RiskEvaluationResult;
import com.edwinagv.risk_credit.dto.domain.RiskLevel;
import com.edwinagv.risk_credit.dto.domain.RuleContext;
import com.edwinagv.risk_credit.dto.domain.RuleOutcome;
import com.edwinagv.risk_credit.providers.AccountingDataProvider;
import com.edwinagv.risk_credit.providers.LegalVerificationProvider;
import com.edwinagv.risk_credit.providers.PaymentHistoryProvider;
import com.edwinagv.risk_credit.rules.RiskRule;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class RuleEngine {

        private final AccountingDataProvider accounting;
        private final PaymentHistoryProvider payments;
        private final LegalVerificationProvider legal;

        private final List<RiskRule> rules;

        public RuleEngine(List<RiskRule> rules,
                          AccountingDataProvider accounting,
                          PaymentHistoryProvider payments,
                          LegalVerificationProvider legal) {
            this.accounting = accounting;
            this.payments = payments;
            this.legal = legal;

            this.rules = new ArrayList<>(rules);
            this.rules.sort(Comparator.comparingInt(RiskRule::getPriority));
        }

        public RiskEvaluationResult evaluate(RequestCredit requestCredit) {

            RuleContext ctx = new RuleContext(requestCredit, accounting, payments, legal, RiskLevel.MEDIUM);
            List<RuleOutcome> outcomes = new ArrayList<>();
            String reason = "Combined rule evaluation";

            for (RiskRule rule : rules) {
                RuleOutcome outcome = rule.evaluate(ctx);
                outcomes.add(outcome);

                if (ctx.getCurrentRisk() == RiskLevel.REJECTED) {
                    reason = "Determinant rule: " + rule.getName();
                    break;
                }
            }

            if (ctx.getCurrentRisk() != RiskLevel.REJECTED) {
                reason = buildReason(outcomes);
            }

            return new RiskEvaluationResult(ctx.getCurrentRisk(), outcomes, reason);
        }

        private String buildReason(List<RuleOutcome> outcomes) {
            StringBuilder sb = new StringBuilder();
            sb.append("Result derived from: ");
            outcomes.stream()
                    .filter(RuleOutcome::isTriggered)
                    .map(RuleOutcome::getRuleName)
                    .distinct()
                    .forEach(name -> sb.append(name).append("; "));
            return sb.toString();
        }


}
