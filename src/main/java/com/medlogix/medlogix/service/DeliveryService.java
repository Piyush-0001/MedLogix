package com.medlogix.medlogix.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.medlogix.medlogix.dto.DeliveryRequest;
import com.medlogix.medlogix.dto.VendorSummary;
import com.medlogix.medlogix.entity.Delivery;
import com.medlogix.medlogix.enums.DeliveryStatus;
import com.medlogix.medlogix.repository.DeliveryRepository;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DeliveryService {

	private final DeliveryRepository deliveryRepository;
	private final EntityManager entityManager;

	private static final BigDecimal PENALTY_RATE = new BigDecimal("0.05");

	@Transactional
	public Delivery createDelivery(DeliveryRequest request) {

		// Duplicate delivery check
		if (deliveryRepository.existsById(request.getDeliveryId())) {
			throw new ResponseStatusException(HttpStatus.CONFLICT, "Delivery ID already exists");
		}

		Delivery delivery = new Delivery();

		delivery.setDeliveryId(request.getDeliveryId());
		delivery.setVendorId(request.getVendorId());
		delivery.setVendorName(request.getVendorName());
		delivery.setContractReference(request.getContractReference());
		delivery.setHospitalName(request.getHospitalName());
		delivery.setPromisedAt(request.getPromisedAt());
		delivery.setActualAt(request.getActualAt());
		delivery.setOriginalPayout(request.getOriginalPayout());

		BigDecimal penalty = BigDecimal.ZERO.setScale(2);

		// Check whether delivery is delayed
		if (request.getActualAt().isAfter(request.getPromisedAt())) {

			delivery.setStatus(DeliveryStatus.DELAYED);

			penalty = request.getOriginalPayout().multiply(PENALTY_RATE).setScale(2, RoundingMode.HALF_UP);

		} else {
			delivery.setStatus(DeliveryStatus.ON_TIME);
		}

		delivery.setPenaltyAmount(penalty);

		delivery.setNetPayout(request.getOriginalPayout().subtract(penalty));

		delivery.setCalculatedAt(LocalDateTime.now());

		entityManager.persist(delivery);
		
		entityManager.flush();

		return delivery;
	}

	public List<Delivery> getAllDeliveries() {
		return deliveryRepository.findAll();
	}
	
	public List<VendorSummary> getVendorSummary() {

	    return deliveryRepository.getVendorSummary(
	            DeliveryStatus.DELAYED);
	}
}