package com.edwinagv.risk_credit.rules;

import com.edwinagv.risk_credit.dto.domain.RuleContext;
import com.edwinagv.risk_credit.dto.domain.RuleOutcome;

public interface RiskRule {
    String getName();
    Integer getPriority();
    RuleOutcome evaluate(RuleContext context);
}
