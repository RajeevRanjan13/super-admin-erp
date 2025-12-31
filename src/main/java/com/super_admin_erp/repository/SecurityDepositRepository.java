package com.super_admin_erp.repository;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.super_admin_erp.model.SecurityDeposit;
import com.super_admin_erp.model.SecurityDepositId;

@Repository
public interface SecurityDepositRepository extends JpaRepository<SecurityDeposit, SecurityDepositId> {

    // Method used by getActiveDepositsForReturn in the service (case-insensitive find)
	List<SecurityDeposit> findByStatusInIgnoreCase(Collection<String> statuses);

    /**
     * Checks if a Return Reference Number is already recorded in any transaction,
     * useful for preventing duplicate return payments.
     */
    boolean existsByReturnReferenceNo(String returnReferenceNo);

    // Note: The service uses JpaRepository.findById() and manually checks the status 
    // for security returns, so no new methods are strictly required here for that flow.
    
    @Query(value = """
            SELECT 
                COUNT(*) AS total_count,
                COALESCE(SUM(deposit_amount), 0) AS total_value
            FROM security_transactions
            WHERE issued_date BETWEEN :startDate AND :endDate
            """,
            nativeQuery = true)
    List<Object[]> getSecuritySummaryByDate(@Param("startDate") LocalDate startDate,
                                            @Param("endDate") LocalDate endDate);



}