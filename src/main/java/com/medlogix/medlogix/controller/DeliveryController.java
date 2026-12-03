package com.medlogix.medlogix.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.medlogix.medlogix.dto.DeliveryRequest;
import com.medlogix.medlogix.entity.Delivery;
import com.medlogix.medlogix.service.DeliveryService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/deliveries")
@RequiredArgsConstructor
public class DeliveryController {

	private final DeliveryService deliveryService;

	@PostMapping
	public ResponseEntity<Delivery> createDelivery(@Valid @RequestBody DeliveryRequest request) {

		return ResponseEntity.status(HttpStatus.CREATED).body(deliveryService.createDelivery(request));
	}

	@GetMapping
	public ResponseEntity<List<Delivery>> getAllDeliveries() {

		return ResponseEntity.ok(deliveryService.getAllDeliveries());
	}
}