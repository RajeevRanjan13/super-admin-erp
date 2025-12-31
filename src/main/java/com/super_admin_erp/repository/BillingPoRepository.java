package com.super_admin_erp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.super_admin_erp.model.BillingPo;

public interface BillingPoRepository extends JpaRepository<BillingPo, String> {
//	Optional<BillingPo> findByVoucherNo(String voucherNo);
//	
//	@Query("select c.voucherNo from BillingPo c")
//	List<String> findAllVoucherList();
//	
//	@Query("select c.invoiceNo from BillingPo c where voucherNo=:voucherNo")
//	 List<String> findPoNumberByVoucherNo(String voucherNo);
//	
//	Optional<BillingPo> findByInvoiceNo(String invoiceNo);
	
	 @Query("SELECT b FROM BillingPo b WHERE b.poNumber.poNumber = :poNumber")
	    List<BillingPo> findByPoNumber(@Param("poNumber") String poNumber);
	 
	  BillingPo findByVoucherNo(String voucherNo);
}
