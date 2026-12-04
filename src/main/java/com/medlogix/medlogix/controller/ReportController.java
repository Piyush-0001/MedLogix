package com.medlogix.medlogix.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.medlogix.medlogix.dto.VendorSummary;
import com.medlogix.medlogix.service.DeliveryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final DeliveryService deliveryService;

    @GetMapping("/vendors")
    public List<VendorSummary> getVendorSummary() {

        return deliveryService.getVendorSummary();
    }
}