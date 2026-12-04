package com.medlogix.medlogix.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.medlogix.medlogix.dto.VendorSummary;
import com.medlogix.medlogix.entity.Delivery;
import com.medlogix.medlogix.enums.DeliveryStatus;

public interface DeliveryRepository extends JpaRepository<Delivery, String>{
	
	@Query("""
	        SELECT new com.medlogix.medlogix.dto.VendorSummary(
	            d.vendorId,
	            MAX(d.vendorName),
	            COUNT(d),
	            SUM(CASE WHEN d.status = :status THEN 1L ELSE 0L END),
	            SUM(d.originalPayout),
	            SUM(d.penaltyAmount),
	            SUM(d.netPayout)
	        )
	        FROM Delivery d
	        GROUP BY d.vendorId
	        ORDER BY d.vendorId
	        """)
	    List<VendorSummary> getVendorSummary(
	            @Param("status") DeliveryStatus status);
}
