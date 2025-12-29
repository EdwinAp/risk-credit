package com.edwinagv.risk_credit.dto.domain;

public enum RiskLevel {

    LOW,
    MEDIUM,
    HIGH,
    REJECTED;

    public RiskLevel increase() {
        switch (this) {
            case LOW: return MEDIUM;
            case MEDIUM: return HIGH;
            case HIGH: return REJECTED;
            default: return REJECTED;
        }
    }

    public RiskLevel decrease() {
        switch (this) {
            case REJECTED: return HIGH;
            case HIGH: return MEDIUM;
            case MEDIUM: return LOW;
            default: return LOW;
        }
    }

}
