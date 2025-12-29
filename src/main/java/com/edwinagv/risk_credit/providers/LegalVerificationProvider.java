package com.edwinagv.risk_credit.providers;

public interface LegalVerificationProvider {

    Boolean hasOngoingCommercialTrial(String companyId);

}
