package com.edwinagv.risk_credit.dto.domain;

import com.edwinagv.risk_credit.dto.RequestCredit;
import com.edwinagv.risk_credit.providers.AccountingDataProvider;
import com.edwinagv.risk_credit.providers.LegalVerificationProvider;
import com.edwinagv.risk_credit.providers.PaymentHistoryProvider;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@AllArgsConstructor
@Data
@Builder
public class RuleContext implements Serializable {

    private final RequestCredit requestCredit;
    private final AccountingDataProvider accounting;
    private final PaymentHistoryProvider payments;
    private final LegalVerificationProvider legal;
    private RiskLevel currentRisk;

}
