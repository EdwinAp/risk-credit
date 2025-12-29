package com.edwinagv.risk_credit.dto.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class RuleOutcome implements Serializable {

    private String ruleName;
    private boolean triggered;
    private String detail;
    private RiskLevel suggestedLevelDelta;

}
