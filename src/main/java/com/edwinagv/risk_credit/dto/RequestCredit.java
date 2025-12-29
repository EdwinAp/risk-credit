package com.edwinagv.risk_credit.dto;

import com.edwinagv.risk_credit.dto.domain.FinancialProduct;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class RequestCredit implements Serializable {

    private String companyId;
    private BigDecimal requestedAmount;
    private FinancialProduct financialProduct;
    private LocalDate requestDate;
    private LocalDate incorporationDate;

}
