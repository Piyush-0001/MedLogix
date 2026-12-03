package com.medlogix.medlogix.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.medlogix.medlogix.entity.Delivery;

public interface DeliveryRepository extends JpaRepository<Delivery, String>{

}
