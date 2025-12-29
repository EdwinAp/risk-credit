package com.edwinagv.risk_credit.dto.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class RiskEvaluationResult implements Serializable {

    private RiskLevel finalRisk;
    private List<RuleOutcome> outcomes;
    private String reason;

}
