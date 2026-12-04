package com.medlogix.medlogix.dto;

import java.math.BigDecimal;

public record VendorSummary(
        String vendorId,
        String vendorName,
        long totalDeliveries,
        long delayedDeliveries,
        BigDecimal totalOriginalPayout,
        BigDecimal totalPenalty,
        BigDecimal totalNetPayout
) {
}