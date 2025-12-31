package com.super_admin_erp.repository;

import com.super_admin_erp.model.DeliveryChallan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DeliveryChallanConfirmationRepository extends JpaRepository<DeliveryChallan, String> {

    // ✅ Fetch distinct customers who have challans
    @Query("SELECT DISTINCT cm.customerID, cm.customerName " +
           "FROM DeliveryChallan dc " +
           "JOIN dc.poNumber po " +
           "JOIN po.customer cm")
    List<Object[]> findDistinctCustomersFromChallan();

    // ✅ Fetch challans by customerId with debug logging
    @Query("SELECT dc FROM DeliveryChallan dc " +
           "JOIN dc.poNumber po " +
           "JOIN po.customer cm " +
           "WHERE cm.customerID = :customerId")
    List<DeliveryChallan> findChallansByCustomer(@Param("customerId") String customerId);
}
