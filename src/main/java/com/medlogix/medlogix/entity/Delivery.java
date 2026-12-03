package com.medlogix.medlogix.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.medlogix.medlogix.enums.DeliveryStatus;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "deliveries")
@Getter
@Setter
@NoArgsConstructor
public class Delivery {

    @Id
    private String deliveryId;

    @Column(nullable = false)
    private String vendorId;

    @Column(nullable = false)
    private String vendorName;

    private String contractReference;

    private String hospitalName;

    @Column(nullable = false)
    private LocalDateTime promisedAt;

    @Column(nullable = false)
    private LocalDateTime actualAt;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal originalPayout;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DeliveryStatus status;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal penaltyAmount;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal netPayout;

    @Column(nullable = false)
    private LocalDateTime calculatedAt;
}