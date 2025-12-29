package com.edwinagv.risk_credit.providers;

public interface PaymentHistoryProvider {

    Boolean hasOverdueDebtMoreThan90Days(String companyId);
    Boolean last12PaymentsExcellent(String companyId);

}
