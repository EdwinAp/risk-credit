package com.edwinagv.risk_credit.providers;

import java.math.BigDecimal;

public interface AccountingDataProvider {

    BigDecimal getAverageMonthlySales(String companyId);

    BigDecimal getLiabilities(String companyId);

    BigDecimal getAssets(String companyId);

}
