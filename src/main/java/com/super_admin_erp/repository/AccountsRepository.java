package com.super_admin_erp.repository;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.super_admin_erp.model.Accounts;
import com.super_admin_erp.model.PurchaseOrder;


public interface AccountsRepository extends JpaRepository<Accounts, String> {

//	 boolean existsByVoucherNo(String voucherNo);
	 
	  @Query(value = "SELECT account_id FROM accounts ORDER BY CAST(SUBSTRING(account_id FROM 3) AS INTEGER) DESC LIMIT 1", nativeQuery = true)
	  String findLastAccountsId();
	  
	  List<Accounts> findByPoNumber(PurchaseOrder poNumber);
	  
	  @Query(value = """
			  SELECT
			      COALESCE(SUM(a.amount), 0),
			      COALESCE(SUM(a.amount_received), 0),
			      COALESCE(SUM(a.it_tds), 0),
			      COALESCE(SUM(a.gst_tds), 0),
			      COALESCE(SUM(a.other_deduction), 0)
			  FROM accounts a
			  WHERE DATE(a.transaction_date) BETWEEN :startDate AND :endDate
			  """, nativeQuery = true)
			  List<Object[]> getDeductionsByFinancialYear(
			      @Param("startDate") Date sqlStart,
			      @Param("endDate") Date sqlEnd);

}
