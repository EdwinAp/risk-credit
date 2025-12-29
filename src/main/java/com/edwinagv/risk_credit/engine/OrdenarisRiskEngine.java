package com.edwinagv.risk_credit.engine;

import com.edwinagv.risk_credit.providers.AccountingDataProvider;
import com.edwinagv.risk_credit.providers.LegalVerificationProvider;
import com.edwinagv.risk_credit.providers.PaymentHistoryProvider;
import com.edwinagv.risk_credit.rules.ActiveDebtRule;
import com.edwinagv.risk_credit.rules.ExcellentHistoryRule;
import com.edwinagv.risk_credit.rules.HighRequestVsSalesRule;
import com.edwinagv.risk_credit.rules.NewCompanyRule;
import com.edwinagv.risk_credit.rules.OpenLegalCaseRule;
import com.edwinagv.risk_credit.rules.StrictProductRule;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@Service
public class OrdenarisRiskEngine {

    private final RuleEngine ruleEngine;

    private final AccountingDataProvider accounting;
    private final PaymentHistoryProvider payments;
    private final LegalVerificationProvider legal;

    @Autowired
    public OrdenarisRiskEngine(AccountingDataProvider accounting, PaymentHistoryProvider payments, LegalVerificationProvider legal) {

        this.accounting = accounting;
        this.payments = payments;
        this.legal = legal;

        this.ruleEngine = new RuleEngine(Arrays.asList(
                new ActiveDebtRule(),
                new HighRequestVsSalesRule(),
                new NewCompanyRule(),
                new OpenLegalCaseRule(),
                new ExcellentHistoryRule(),
                new StrictProductRule()
        ), accounting, payments, legal);
    }

    public RuleEngine getRuleEngine() {
        return ruleEngine;
    }

}
