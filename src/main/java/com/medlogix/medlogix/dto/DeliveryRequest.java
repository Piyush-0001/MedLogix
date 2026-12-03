package com.medlogix.medlogix.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DeliveryRequest {

    @NotBlank(message = "Delivery ID is required")
    private String deliveryId;

    @NotBlank(message = "Vendor ID is required")
    private String vendorId;

    @NotBlank(message = "Vendor name is required")
    private String vendorName;

    private String contractReference;

    private String hospitalName;

    @NotNull(message = "Promised delivery time is required")
    private LocalDateTime promisedAt;

    @NotNull(message = "Actual delivery time is required")
    private LocalDateTime actualAt;

    @NotNull(message = "Original payout is required")
    @DecimalMin(value = "0.00", message = "Payout cannot be negative")
    @Digits(integer = 10, fraction = 2)
    private BigDecimal originalPayout;
}