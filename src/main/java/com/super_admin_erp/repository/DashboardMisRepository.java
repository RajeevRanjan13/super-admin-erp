package com.super_admin_erp.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.super_admin_erp.model.PurchaseOrder;

//public interface DashboardMisRepository extends JpaRepository<DashboardMis, Long>{
	public interface DashboardMisRepository extends JpaRepository<PurchaseOrder, String>{

		
		
		@Query("SELECT COUNT(po.vendorPoNumber) FROM GeneratePo po WHERE po.fyId.fyId = :fyId")
		Long countGeneratedPosByFyId(@Param("fyId") String fyId); 
		
//		@Query("SELECT SUM(po.grandTotal) FROM GeneratePo po WHERE po.fyId.fyId = :fyId")
		@Query("SELECT SUM(po.grandTotal) FROM GeneratePo po WHERE po.vendorPoDate BETWEEN :startDate AND :endDate")
		 Double countSumGeneratedPosByDateRange(@Param("startDate") java.time.LocalDate startDate,
                 @Param("endDate") java.time.LocalDate endDate);

		
		@Query("SELECT SUM(dc.enteredAmount) FROM DeliveryChallan dc WHERE dc.challanDate BETWEEN :startDate AND :endDate")
		 Double countSumDeliveryChallanDateRange(@Param("startDate") java.time.LocalDate startDate,
                @Param("endDate") java.time.LocalDate endDate);
		
	    // Query 2: Count of Received Invoices (from vendor_po_invoice)
	    // Filters on the 'invoiceReceivedDate' column using the financial year date range.
	    @Query("SELECT COUNT(inv.invoiceId) FROM VendorPoInvoice inv WHERE inv.invoiceReceivedDate BETWEEN :startDate AND :endDate")
	    Long countReceivedInvoicesByDateRange(@Param("startDate") java.time.LocalDate startDate,
	                                          @Param("endDate") java.time.LocalDate endDate);
	    
	    
	    @Query("SELECT SUM(po.totAmtWithTax) FROM PurchaseOrder po WHERE po.poDate BETWEEN :startDate AND :endDate")
	    Double countSumReceivedPurchaseOrderByDateRange(@Param("startDate") java.time.LocalDate startDate,
	                                          @Param("endDate") java.time.LocalDate endDate);
	    
	    @Query("SELECT SUM(po.total) FROM GeneratePo po WHERE po.vendorPoDate BETWEEN :startDate AND :endDate")
    	Double sumIssuedPoAmountByDateRange(@Param("startDate") java.time.LocalDate startDate,
    	                                    @Param("endDate") java.time.LocalDate endDate);

    	// Query 4: Sum of Delivered Challan Amount (DeliveryChallan.enteredAmount) filtered by date range
    	// This remains the same
    	@Query("SELECT SUM(dc.enteredAmount) FROM DeliveryChallan dc WHERE dc.challanDate BETWEEN :startDate AND :endDate")
    	Double sumDeliveredChallanAmountByDateRange(@Param("startDate") java.time.LocalDate startDate,
    	                                            @Param("endDate") java.time.LocalDate endDate);
// as told sir amount with taking dates
		
//
////	count supply amc subscriptions
//	@Query("SELECT COUNT(DISTINCT c.id) FROM PurchaseOrder c WHERE c.poType ='Product' and c.poDate LIKE %:year")
//    int  countNoOfSupply(@Param("year") String year);
//	@Query("SELECT COUNT(DISTINCT c.id) FROM PurchaseOrder c WHERE c.poType ='AMC' and c.poDate LIKE %:year")
//    int  countNoOfServices(@Param("year") String year);
//	@Query("SELECT COUNT(DISTINCT c.id) FROM PurchaseOrder c WHERE c.poType ='Subscription' and c.poDate LIKE %:year")
//    int  countNoOfSubscription(@Param("year") String year);
//	@Query("SELECT COUNT(DISTINCT c.id) FROM PurchaseOrder c WHERE c.poType ='Network' and c.poDate LIKE %:year")
//    int  countNoOfNetwork(@Param("year") String year);
//	@Query("SELECT COUNT(DISTINCT c.id) FROM PurchaseOrder c WHERE c.poType ='Product+AMC' and c.poDate LIKE %:year")
//    int  countNoOfSupplyAMC(@Param("year") String year);
//	
//	
//	@Query("SELECT COUNT(DISTINCT c.id) FROM PurchaseOrder c")
//    int  countNoOfReceivedPO();
//	
//	@Query("SELECT COUNT(DISTINCT c.id) FROM PurchaseOrder c WHERE c.poDate LIKE %:year")
//	int countNoOfReceivedPOByYear(@Param("year") String year);
//	
////	@Query("SELECT COUNT(DISTINCT c.id) FROM PurchaseOrder c WHERE c.poDate LIKE %:year")
////	int countNoOfReceivedPOByYearAmount(@Param("year") String year);
//	
//	@Query(
//		    value = """
//		        SELECT
//		            COALESCE(SUM(
//		                CASE 
//		                    WHEN po.potype = 'Product' THEN 
//		                        CAST(REPLACE(i.totalprice, ',', '') AS DOUBLE PRECISION)
//		                    WHEN po.potype = 'AMC' THEN 
//		                        CAST(REPLACE(amc.quantity, ',', '') AS DOUBLE PRECISION) *
//		                        CAST(REPLACE(amc.unitprice, ',', '') AS DOUBLE PRECISION)
//		                    WHEN po.potype = 'Product+AMC' THEN 
//		                        COALESCE(CAST(REPLACE(i.totalprice, ',', '') AS DOUBLE PRECISION), 0) + 
//		                        COALESCE(
//		                            CAST(REPLACE(amc.quantity, ',', '') AS DOUBLE PRECISION) *
//		                            CAST(REPLACE(amc.unitprice, ',', '') AS DOUBLE PRECISION),
//		                        0)
//		                    ELSE 0
//		                END
//		            ), 0) AS total_amount
//		        FROM purchase_orders po
//		        LEFT JOIN purchase_order_items i ON po.id = i.bidnumber
//		        LEFT JOIN purchase_order_item_amc amc ON po.id = amc.bidnumber
//		        WHERE po.podate LIKE %:year
//		        """,
//		    nativeQuery = true
//		)
//		Double getTotalAmountByPoTypeAndYear(@Param("year") String year);
//	
//	
//	
//	
//	
//	
//	@Query("SELECT COUNT(DISTINCT c.id) FROM GeneratedPoProduct c")
//    int  countNoOfIssuedPO();
////	@Query("SELECT COUNT(DISTINCT c.id) FROM GeneratedPoProduct c  WHERE c.issuedPoDate LIKE %:year")
////    int  countNoOfIssuedPOByYear(@Param("year") String year);
//	
//	@Query("SELECT COUNT(DISTINCT c.id) FROM GeneratedPoProduct c WHERE EXTRACT(YEAR FROM c.issuedPoDate) = :year")
//	int  countNoOfIssuedPOByYear(@Param("year") int year);
//	
//	
//	@Query("SELECT SUM(c.total) FROM GeneratedPoProduct c WHERE EXTRACT(YEAR FROM c.issuedPoDate) = :year")
//	Double  countNoOfIssuedPOByYearAmount(@Param("year") int year);
//	
//	
//	
//	@Query("SELECT COUNT(DISTINCT c.id) FROM Inspection c")
//	int  countNoOfInspectedPO(); 
//	@Query("SELECT COUNT(DISTINCT c.id) FROM GeneratedPoProduct c WHERE EXTRACT(YEAR FROM c.issuedPoDate) = :year AND c.inspectionStatus = 'Partial'")
//	int  countNoOfInspectedPartialPOByYear(@Param("year") int year);
//	
//	@Query("SELECT COUNT(DISTINCT c.id) FROM GeneratedPoProduct c WHERE EXTRACT(YEAR FROM c.issuedPoDate) = :year AND c.inspectionStatus = 'Done'")
//	int  countNoOfInspectedFullPOByYear(@Param("year") int year);
//	
//	@Query("SELECT COUNT(DISTINCT c.id) FROM DeliveryChallan c")
//	int  countNoOfChallanPO();
//	
//	@Query("SELECT COUNT(DISTINCT c.id) FROM DeliveryChallan c  WHERE EXTRACT(YEAR FROM c.challanDate) = :year")
//	int  countNoOfChallanPOByYear(@Param("year") int year);
//	
//	
//	@Query("SELECT SUM(c.totalAmount) FROM DeliveryChallan c  WHERE EXTRACT(YEAR FROM c.challanDate) = :year")
//	Double   countNoOfChallanPOByYearAmount(@Param("year") int year);
	
//	@Query("SELECT SUM(c.totalAmount) " +
			@Query("SELECT SUM(c.enteredAmount) " +
		       "FROM DeliveryChallan c " +
		       "WHERE c.challanDate BETWEEN :startDate AND :endDate")
		Double countNoOfChallanPOByYearAmount(@Param("startDate") LocalDate startDate,
		                                      @Param("endDate") LocalDate endDate);
			
			
			@Query("SELECT SUM(c.grandTotal) " +
				       "FROM GeneratePo c " +
				       "WHERE c.vendorPoDate BETWEEN :startDate AND :endDate")
				Double countNoOfIssuedPOByYearAmount(@Param("startDate") LocalDate startDate,
				                                      @Param("endDate") LocalDate endDate);
//	
			@Query("SELECT SUM(c.grandTotal) " +
				       "FROM GeneratePo c " +
				       "WHERE c.vendorPoDate BETWEEN :startDate AND :endDate")
				Double countNoOfReceivedVendorPOByYearAmount(@Param("startDate") LocalDate startDate,
				                                      @Param("endDate") LocalDate endDate);
			
//	@Query("SELECT COUNT(DISTINCT c.id) FROM PurchaseOrder c where c.poType='Product' ")
//	int  receivedSupplyCount();
//	
//	@Query("SELECT COUNT(DISTINCT c.id) FROM PurchaseOrder c where c.poType='AMC'")
//	int  receivedServicesCount();
//	
//	/* ----------  MONTH‑WISE COUNTS  ---------- */
//
//    /**
//     * Counts PurchaseOrders per calendar month inside the given date range.
//     * <p>
//     * The `po_date` column is stored as VARCHAR in “dd-MMM-yyyy” form,
//     * e.g. "04-sep-2024". We normalise the case, parse to a Date,
//     * then truncate to the first of the month and group.
//     */

	
	//	@Query(value =
//		       "SELECT to_char(date_trunc('month', " +
//		    	       "       to_date(initcap(podate), 'DD-Mon-YYYY')), 'YYYY-MM') AS month, " +
//		    	       "       COUNT(*) AS cnt " +
//		    	       "FROM purchase_orders " +
//		    	       "WHERE to_date(initcap(podate), 'DD-Mon-YYYY') BETWEEN :from AND :to " +
//		    	       "GROUP BY month " +
//		    	       "ORDER BY month",
//		    	       nativeQuery = true)
//		    	List<MonthCount> poPerMonth(@Param("from") LocalDate from,
//		    	                            @Param("to")   LocalDate to);
//	
//	@Query(value = """
//	        SELECT to_char(date_trunc('month', po_date), 'YYYY-MM') AS month,
//	               COUNT(*) AS cnt
//	        FROM purchase_order
//	        WHERE po_date BETWEEN :from AND :to
//	        GROUP BY month
//	        ORDER BY month
//	        """,
//	       nativeQuery = true)
//	List<MonthCount> poPerMonth(@Param("from") LocalDate from,
//	                            @Param("to")   LocalDate to);
	
	
	
	
//	/* ─────────  AMC “unit_price” summed per month  ───────── */
//	@Query(value =
//	       "SELECT to_char(date_trunc('month', " +
//	       "       to_date(initcap(p.podate), 'DD-Mon-YYYY')), 'YYYY-MM') AS month, " +
//	       "       SUM( regexp_replace(amc.unitprice , '[^0-9.]', '', 'g')::numeric ) AS amt " +
//	       "FROM purchase_orders p " +
//	       "JOIN purchase_order_item_amc amc ON amc.bidnumber = p.id " +   
//	       "WHERE to_date(initcap(p.podate), 'DD-Mon-YYYY') BETWEEN :from AND :to " +
//	       "GROUP BY month " +
//	       "ORDER BY month",
//	       nativeQuery = true)
//	List<MonthAmount> serviceAmountPerMonth(@Param("from") LocalDate from,
//	                                        @Param("to")   LocalDate to);
//
//
//	/* ─────────  Product “total_price” summed per month  ───────── */
//	@Query(value =
//	       "SELECT to_char(date_trunc('month', " +
//	       "       to_date(initcap(p.podate), 'DD-Mon-YYYY')), 'YYYY-MM') AS month, " +
//	       "       SUM( regexp_replace(it.totalprice , '[^0-9.]', '', 'g')::numeric ) AS amt " +
//	       "FROM purchase_orders p " +
//	       "JOIN purchase_order_items it ON it.bidnumber = p.id " +       
//	       "WHERE to_date(initcap(p.podate), 'DD-Mon-YYYY') BETWEEN :from AND :to " +
//	       "GROUP BY month " +
//	       "ORDER BY month",
//	       nativeQuery = true)
//	List<MonthAmount> productAmountPerMonth(@Param("from") LocalDate from,
//	                                        @Param("to")   LocalDate to);
//
//    /* Convenience overload – whole year in one call */
//    default List<MonthCount> poPerMonth(int year) {
//        LocalDate from = LocalDate.of(year, 1, 1);
//        LocalDate to   = LocalDate.of(year, 12, 31);
//        return poPerMonth(from, to);
//    }
	
//    
//    
//    
//    
//    @Query("SELECT i.partNo as partNo, i.eddDate as eddDate, i.qty as qty, p.referenceNo as referenceNo, p.gemPo as PoNumber " +
//    	       "FROM GeneratePoItem i JOIN i.poProduct p " +
//    	       "WHERE i.eddDate BETWEEN :start AND :end")
//    	List<PoEddItemDTO> findItemsWithEddDateBetween(@Param("start") Date start,
//    	                                                @Param("end") Date end);
//    
//    
////    @Query("SELECT new com.yourpackage.dto.PartialInspectionItemDTO(p.referenceNo, i.partNo, i.description, i.inspectionDate, i.qty) " +
////    	       "FROM GeneratePoItem i JOIN i.poProduct p WHERE p.inspectionStatus = 'partial'")
////    	List<PartialInspectionItemDTOMIS> findPartialInspectionItemDetails();
//    
//    
//  
//    @Query("""
//    	    SELECT COUNT(DISTINCT c.id)
//    	    FROM PurchaseOrder c
//    	    WHERE c.poType = 'Product'
//    	      AND (
//    	        ( 
//    	          c.poDate LIKE %:startYear% AND (
//    	            c.poDate LIKE '%-Apr-%' OR
//    	            c.poDate LIKE '%-May-%' OR
//    	            c.poDate LIKE '%-Jun-%' OR
//    	            c.poDate LIKE '%-Jul-%' OR
//    	            c.poDate LIKE '%-Aug-%' OR
//    	            c.poDate LIKE '%-Sep-%' OR
//    	            c.poDate LIKE '%-Oct-%' OR
//    	            c.poDate LIKE '%-Nov-%' OR
//    	            c.poDate LIKE '%-Dec-%'
//    	          )
//    	        )
//    	        OR
//    	        (
//    	          c.poDate LIKE %:nextYear% AND (
//    	            c.poDate LIKE '%-Jan-%' OR
//    	            c.poDate LIKE '%-Feb-%' OR
//    	            c.poDate LIKE '%-Mar-%'
//    	          )
//    	        )
//    	      )
//    	""")
//    	int countNoOfSupplyForFinancialYear(@Param("startYear") String startYear, @Param("nextYear") String nextYear);
//    
//    
//    @Query("""
//    	    SELECT COUNT(DISTINCT c.id)
//    	    FROM PurchaseOrder c
//    	    WHERE c.poType = 'AMC'
//    	      AND (
//    	        ( 
//    	          c.poDate LIKE %:startYear% AND (
//    	            c.poDate LIKE '%-Apr-%' OR
//    	            c.poDate LIKE '%-May-%' OR
//    	            c.poDate LIKE '%-Jun-%' OR
//    	            c.poDate LIKE '%-Jul-%' OR
//    	            c.poDate LIKE '%-Aug-%' OR
//    	            c.poDate LIKE '%-Sep-%' OR
//    	            c.poDate LIKE '%-Oct-%' OR
//    	            c.poDate LIKE '%-Nov-%' OR
//    	            c.poDate LIKE '%-Dec-%'
//    	          )
//    	        )
//    	        OR
//    	        (
//    	          c.poDate LIKE %:nextYear% AND (
//    	            c.poDate LIKE '%-Jan-%' OR
//    	            c.poDate LIKE '%-Feb-%' OR
//    	            c.poDate LIKE '%-Mar-%'
//    	          )
//    	        )
//    	      )
//    	""")
//    	int countNoOfServicesForFinancialYear(@Param("startYear") String startYear, @Param("nextYear") String nextYear);
//    
//
    @Query("""
    	       SELECT COUNT(DISTINCT c.poNumber)
    	       FROM PurchaseOrder c
    	       WHERE c.poType = 'Product'
    	         AND c.poDate BETWEEN :fromDate AND :toDate
    	       """)
    	int countNoOfProductsForFinancialYear(@Param("fromDate") LocalDate fromDate,
    	                                      @Param("toDate") LocalDate toDate);
    
    
    @Query("""
 	       SELECT COUNT(DISTINCT c.poNumber)
 	       FROM PurchaseOrder c
 	       WHERE c.poType = 'AMC'
 	         AND c.poDate BETWEEN :fromDate AND :toDate
 	       """)
 	int countNoOfServicesForFinancialYear(@Param("fromDate") LocalDate fromDate,
 	                                      @Param("toDate") LocalDate toDate);
    
    @Query("""
  	       SELECT COUNT(DISTINCT c.poNumber)
  	       FROM PurchaseOrder c
  	       WHERE c.poType = 'Project'
  	         AND c.poDate BETWEEN :fromDate AND :toDate
  	       """)
  	int countNoOfProjectForFinancialYear(@Param("fromDate") LocalDate fromDate,
  	                                      @Param("toDate") LocalDate toDate);
    
    
    
	@Query("""
			SELECT SUM(c.totAmtWithTax) 
		       FROM PurchaseOrder c 
		       WHERE c.poType = 'Project'
	  	       AND c.poDate BETWEEN :fromDate AND :toDate
	  	       """)
		Double sumofTotalAmtWithTaxProject(@Param("fromDate") LocalDate fromDate,
                  @Param("toDate") LocalDate toDate);
    
    
	@Query("""
			SELECT SUM(c.totAmtWithTax) 
		       FROM PurchaseOrder c 
		       WHERE c.poType = 'Product'
	  	       AND c.poDate BETWEEN :fromDate AND :toDate
	  	       """)
		Double sumofTotalAmtWithTaxProduct(@Param("fromDate") LocalDate fromDate,
                  @Param("toDate") LocalDate toDate);
    
	
	@Query("""
			SELECT SUM(c.totAmtWithTax) 
		       FROM PurchaseOrder c 
		       WHERE c.poType = 'AMC'
	  	       AND c.poDate BETWEEN :fromDate AND :toDate
	  	       """)
		Double sumofTotalAmtWithTaxAMC(@Param("fromDate") LocalDate fromDate,
                  @Param("toDate") LocalDate toDate);
    
	
    
//    @Query("""
//    	    SELECT COUNT(DISTINCT c.id)
//    	    FROM PurchaseOrder c
//    	    WHERE c.poType = 'Subscription'
//    	      AND (
//    	        ( 
//    	          c.poDate LIKE %:startYear% AND (
//    	            c.poDate LIKE '%-Apr-%' OR
//    	            c.poDate LIKE '%-May-%' OR
//    	            c.poDate LIKE '%-Jun-%' OR
//    	            c.poDate LIKE '%-Jul-%' OR
//    	            c.poDate LIKE '%-Aug-%' OR
//    	            c.poDate LIKE '%-Sep-%' OR
//    	            c.poDate LIKE '%-Oct-%' OR
//    	            c.poDate LIKE '%-Nov-%' OR
//    	            c.poDate LIKE '%-Dec-%'
//    	          )
//    	        )
//    	        OR
//    	        (
//    	          c.poDate LIKE %:nextYear% AND (
//    	            c.poDate LIKE '%-Jan-%' OR
//    	            c.poDate LIKE '%-Feb-%' OR
//    	            c.poDate LIKE '%-Mar-%'
//    	          )
//    	        )
//    	      )
//    	""")
//    	int countNoOfSubscriptionForFinancialYear(@Param("startYear") String startYear, @Param("nextYear") String nextYear);
//    
//
//
//    @Query("""
//    	    SELECT COUNT(DISTINCT c.id)
//    	    FROM PurchaseOrder c
//    	    WHERE c.poType = 'Network'
//    	      AND (
//    	        ( 
//    	          c.poDate LIKE %:startYear% AND (
//    	            c.poDate LIKE '%-Apr-%' OR
//    	            c.poDate LIKE '%-May-%' OR
//    	            c.poDate LIKE '%-Jun-%' OR
//    	            c.poDate LIKE '%-Jul-%' OR
//    	            c.poDate LIKE '%-Aug-%' OR
//    	            c.poDate LIKE '%-Sep-%' OR
//    	            c.poDate LIKE '%-Oct-%' OR
//    	            c.poDate LIKE '%-Nov-%' OR
//    	            c.poDate LIKE '%-Dec-%'
//    	          )
//    	        )
//    	        OR
//    	        (
//    	          c.poDate LIKE %:nextYear% AND (
//    	            c.poDate LIKE '%-Jan-%' OR
//    	            c.poDate LIKE '%-Feb-%' OR
//    	            c.poDate LIKE '%-Mar-%'
//    	          )
//    	        )
//    	      )
//    	""")
//    	int countNoOfNetworkForFinancialYear(@Param("startYear") String startYear, @Param("nextYear") String nextYear);
//    
//    
//
//    @Query("""
//    	    SELECT COUNT(DISTINCT c.id)
//    	    FROM PurchaseOrder c
//    	    WHERE c.poType = 'Network'
//    	      AND (
//    	        ( 
//    	          c.poDate LIKE %:startYear% AND (
//    	            c.poDate LIKE '%-Apr-%' OR
//    	            c.poDate LIKE '%-May-%' OR
//    	            c.poDate LIKE '%-Jun-%' OR
//    	            c.poDate LIKE '%-Jul-%' OR
//    	            c.poDate LIKE '%-Aug-%' OR
//    	            c.poDate LIKE '%-Sep-%' OR
//    	            c.poDate LIKE '%-Oct-%' OR
//    	            c.poDate LIKE '%-Nov-%' OR
//    	            c.poDate LIKE '%-Dec-%'
//    	          )
//    	        )
//    	        OR
//    	        (
//    	          c.poDate LIKE %:nextYear% AND (
//    	            c.poDate LIKE '%-Jan-%' OR
//    	            c.poDate LIKE '%-Feb-%' OR
//    	            c.poDate LIKE '%-Mar-%'
//    	          )
//    	        )
//    	      )
//    	""")
//    	int countNoOfSupplyAMCForFinancialYear(@Param("startYear") String startYear, @Param("nextYear") String nextYear);
//    
//	
//	
//   
//	
//    
//    
////    Distributor Order Issued 
//    @Query(value = "SELECT SUM(total) FROM generatedpoproduct " +
//            "WHERE issuedpodate BETWEEN :fromDate AND :toDate", nativeQuery = true)
//    Double sumTotalFromAprilToDec(@Param("fromDate") Date fromDate, @Param("toDate") Date toDate);
//
//    @Query(value = "SELECT SUM(total) FROM generatedpoproduct " +
//            "WHERE issuedpodate BETWEEN :fromDate AND :toDate", nativeQuery = true)
//    Double sumTotalFromJanToMar(@Param("fromDate") Date fromDate, @Param("toDate") Date toDate);
//    
//    
////    Distributor Order Received
//    @Query(value = """
//    	    SELECT COALESCE(SUM(gpi.totalprice), 0) 
//    	    FROM issuedpochallan ipc
//    	    JOIN issuedpochallanitem ipci ON ipci.issued_po_challan_id = ipc.id
//    	    JOIN generatepoitem gpi ON CAST(gpi.id AS CHAR) = ipci.itemidgpo
//    	    WHERE ipc.challandate BETWEEN :startDate AND :endDate
//    	""", nativeQuery = true)
//    	Double getTotalInvoiceAmountByFinancialYear(@Param("startDate") Date startDate, @Param("endDate") Date endDate);
//    
//    
////    Distibutor EDD in processing
//    @Query(value = """
//    	    SELECT COALESCE(SUM(gpi.totalprice), 0)
//    	    FROM generatepoitem gpi
//    	    WHERE gpi.edddate BETWEEN :start AND :end
//    	      AND gpi.adddate IS NULL
//    	""", nativeQuery = true)
//    	Double getTotalPriceByEddDateAndAddDateNull(@Param("start") Date start, @Param("end") Date end);
//    
//    
//    
////    Purchase_order
//    // 🟢 Sum of totalPrice from purchase_order_items
//    @Query(value = """
//        SELECT SUM(
//            CAST(REPLACE(poi.totalprice, ',', '') AS NUMERIC)
//        )
//        FROM purchase_orders po
//        JOIN purchase_order_items poi ON po.id = poi.bidnumber
//        WHERE to_date(po.podate, 'DD-Mon-YYYY') BETWEEN :fromDate AND :toDate
//    """, nativeQuery = true)  
//    Double sumItemTotalPrice(@Param("fromDate") Date fromDate, @Param("toDate") Date toDate);
//    
// // 🔵 Sum of quantity * unitPrice from purchase_order_item_amc
//    @Query(value = """
//        SELECT SUM(
//            CAST(REPLACE(amc.quantity, ',', '') AS NUMERIC) * 
//            CAST(REPLACE(amc.unitprice, ',', '') AS NUMERIC)
//        )
//        FROM purchase_orders po
//        JOIN purchase_order_item_amc amc ON po.id = amc.bidnumber
//        WHERE to_date(po.podate, 'DD-Mon-YYYY') BETWEEN :fromDate AND :toDate
//    """, nativeQuery = true)
//    Double sumAmcPrice(@Param("fromDate") Date fromDate, @Param("toDate") Date toDate);
//    
//    
////    delivery challan
//    @Query(value = "SELECT COALESCE(SUM(dc.totalamount), 0) FROM deliverychallan dc " +
//            "WHERE dc.challandate >= CAST(:startDate AS DATE) AND dc.challandate <= CAST(:endDate AS DATE)", nativeQuery = true)
//Double getChallanTotalAmountBetweenDates(@Param("startDate") String startDate,
//                                      @Param("endDate") String endDate);
//    
	
    
    
    
    
//    ============================new 
    
    @Query("SELECT MONTH(p.poDate) as month, COUNT(p) as count " +
    	       "FROM PurchaseOrder p " +
    	       "WHERE p.poDate BETWEEN :startDate AND :endDate " +
    	       "GROUP BY MONTH(p.poDate) " +
    	       "ORDER BY MONTH(p.poDate)")
    	List<Object[]> findPoCountsByMonth(@Param("startDate") LocalDate startDate,
    	                                   @Param("endDate") LocalDate endDate);

    	
//    	@Query("SELECT MONTH(p.poDate) as month, SUM(p.total) as totalAmount " +
//    		       "FROM PurchaseOrder p " +
//    		       "WHERE p.poDate BETWEEN :startDate AND :endDate " +
//    		       "GROUP BY MONTH(p.poDate) " +
//    		       "ORDER BY MONTH(p.poDate)")
//    		List<Object[]> findPoAmountsByMonth(@Param("startDate") LocalDate startDate,
//    		                                    @Param("endDate") LocalDate endDate);
    		
    		
    	@Query(value = """
    		    SELECT 
    		        EXTRACT(MONTH FROM p.po_date) AS month,
    		        CAST(SUM(p.tot_amt_with_tax) AS DOUBLE PRECISION) AS totalAmount
    		    FROM purchase_order p
    		    WHERE p.po_date BETWEEN :startDate AND :endDate
    		    GROUP BY EXTRACT(MONTH FROM p.po_date)
    		    ORDER BY EXTRACT(MONTH FROM p.po_date)
    		    """,
    		    nativeQuery = true)
    		List<Object[]> findPoAmountsByMonth(
    		        @Param("startDate") LocalDate startDate,
    		        @Param("endDate") LocalDate endDate);



    		
//    		@Query("SELECT FUNCTION('MONTH', p.poDate) as month, SUM(p.amount) as totalAmount " +
//    			       "FROM PurchaseOrder p " +
//    			       "WHERE p.poDate BETWEEN :startDate AND :endDate " +
//    			       "GROUP BY FUNCTION('MONTH', p.poDate) " +
//    			       "ORDER BY FUNCTION('MONTH', p.poDate)")
//    			List<Object[]> findPoAmountsByMonth(@Param("startDate") LocalDate startDate,
//    			                                    @Param("endDate") LocalDate endDate);
    		
    		@Query(value = 
    	    	    "SELECT COUNT(DISTINCT dc.po_number) " +
    	    	    "FROM delivery_challan dc " +
    	    	    "LEFT JOIN billing_po bp ON dc.po_number = bp.po_number " +
    	    	    "WHERE dc.challan_date BETWEEN :startDate AND :endDate " +
    	    	    "AND bp.po_number IS NULL",
    	    	    nativeQuery = true)
    	    	Long countBillingPendingByDateRange(@Param("startDate") LocalDate startDate,
    	    	                                     @Param("endDate") LocalDate endDate);


    	    	/**
    	    	 * Count Payment Pending Order
    	    	 * Logic: Billing exists but payment_date is NULL
    	    	 * 
    	    	 * @param startDate Financial year start date
    	    	 * @param endDate Financial year end date
    	    	 * @return Count of orders with billing done but payment pending
    	    	 */
    	    	@Query(value = 
    	    	    "SELECT COUNT(DISTINCT po_number) " +
    	    	    "FROM billing_po " +
    	    	    "WHERE invoice_date BETWEEN :startDate AND :endDate " +
    	    	    "AND payment_date IS NULL",
    	    	    nativeQuery = true)
    	    	Long countPaymentPendingByDateRange(@Param("startDate") LocalDate startDate,
    	    	                                     @Param("endDate") LocalDate endDate);
    	    	
    	    	
    	    	@Query(value =
    	        	    "SELECT COALESCE(COUNT(DISTINCT po.po_number), 0) " +
    	        	    "FROM purchase_order po " +
    	        	    "WHERE po.po_date BETWEEN :startDate AND :endDate " +
    	        	    "AND po.po_number NOT IN ( " +
    	        	    "    SELECT gp.po_number FROM generate_po gp WHERE gp.po_number IS NOT NULL " +
    	        	    ")",
    	        	    nativeQuery = true)
    	        	Long countPendingUploadByDateRange(@Param("startDate") LocalDate startDate,
    	        	                                   @Param("endDate") LocalDate endDate);

    	        	/**
    	        	 * 2️⃣ Pending Delivery (EDD done, ADD not done)
    	        	 */
    	        	@Query(value =
    	        	    "SELECT COALESCE(COUNT(DISTINCT gpp.item_id), 0) " +
    	        	    "FROM generate_po_product gpp " +
    	        	    "JOIN generate_po gp ON gp.vendor_po_number = gpp.vendor_po_number " +
    	        	    "WHERE gp.vendor_po_date BETWEEN :startDate AND :endDate " +
    	        	    "AND gpp.edd_date IS NOT NULL " +
    	        	    "AND gpp.add_date IS NULL",
    	        	    nativeQuery = true)
    	        	Long countPendingDeliveryByDateRange(@Param("startDate") LocalDate startDate,
    	        	                                     @Param("endDate") LocalDate endDate);

    	        	/**
    	        	 * 3️⃣ Delivery Pending (DC not created)
    	        	 */
    	        	@Query(value =
    	        	    "SELECT COALESCE(COUNT(DISTINCT gp.vendor_po_number), 0) " +
    	        	    "FROM generate_po gp " +
    	        	    "LEFT JOIN delivery_challan dc ON dc.po_number = gp.po_number " +
    	        	    "WHERE gp.vendor_po_date BETWEEN :startDate AND :endDate " +
    	        	    "AND dc.po_number IS NULL",
    	        	    nativeQuery = true)
    	        	Long countDeliveryPendingByDateRange(@Param("startDate") LocalDate startDate,
    	        	                                     @Param("endDate") LocalDate endDate);
    	        	
    	        	
    	        	///>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>.monika3>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>.
    	    		///// ============== EXCEPTION DELAYS - VENDOR PO GENERATION ==============

    	    @Query(value = 
    	        "SELECT COALESCE(COUNT(DISTINCT po.po_number), 0) " +
    	        "FROM purchase_order po " +
    	        "WHERE po.po_date BETWEEN :startDate AND :endDate " +
    	        "AND po.po_number NOT IN (SELECT gp.po_number FROM generate_po gp WHERE gp.po_number IS NOT NULL) " +
    	        "AND (CURRENT_DATE - po.po_date) > 5",
    	        nativeQuery = true)
    	    Long countVendorPoDelayMoreThan5Days(@Param("startDate") LocalDate startDate,
    	                                         @Param("endDate") LocalDate endDate);

    	    @Query(value = 
    	        "SELECT COALESCE(COUNT(DISTINCT po.po_number), 0) " +
    	        "FROM purchase_order po " +
    	        "WHERE po.po_date BETWEEN :startDate AND :endDate " +
    	        "AND po.po_number NOT IN (SELECT gp.po_number FROM generate_po gp WHERE gp.po_number IS NOT NULL) " +
    	        "AND (CURRENT_DATE - po.po_date) > 10",
    	        nativeQuery = true)
    	    Long countVendorPoDelayMoreThan10Days(@Param("startDate") LocalDate startDate,
    	                                          @Param("endDate") LocalDate endDate);

    	    @Query(value = 
    	        "SELECT COALESCE(COUNT(DISTINCT po.po_number), 0) " +
    	        "FROM purchase_order po " +
    	        "WHERE po.po_date BETWEEN :startDate AND :endDate " +
    	        "AND po.po_number NOT IN (SELECT gp.po_number FROM generate_po gp WHERE gp.po_number IS NOT NULL) " +
    	        "AND (CURRENT_DATE - po.po_date) > 15",
    	        nativeQuery = true)
    	    Long countVendorPoDelayMoreThan15Days(@Param("startDate") LocalDate startDate,
    	                                          @Param("endDate") LocalDate endDate);

    	    // ============== EXCEPTION DELAYS - SUPPLY ==============

    	    @Query(value =
    	        "SELECT COALESCE(COUNT(DISTINCT gpp.item_id), 0) " +
    	        "FROM generate_po_product gpp " +
    	        "JOIN generate_po gp ON gp.vendor_po_number = gpp.vendor_po_number " +
    	        "WHERE gp.vendor_po_date BETWEEN :startDate AND :endDate " +
    	        "AND gpp.edd_date IS NOT NULL " +
    	        "AND gpp.add_date IS NULL " +
    	        "AND (CURRENT_DATE - gpp.edd_date) > 5",
    	        nativeQuery = true)
    	    Long countSupplyDelayMoreThan5Days(@Param("startDate") LocalDate startDate,
    	                                       @Param("endDate") LocalDate endDate);

    	    @Query(value =
    	        "SELECT COALESCE(COUNT(DISTINCT gpp.item_id), 0) " +
    	        "FROM generate_po_product gpp " +
    	        "JOIN generate_po gp ON gp.vendor_po_number = gpp.vendor_po_number " +
    	        "WHERE gp.vendor_po_date BETWEEN :startDate AND :endDate " +
    	        "AND gpp.edd_date IS NOT NULL " +
    	        "AND gpp.add_date IS NULL " +
    	        "AND (CURRENT_DATE - gpp.edd_date) > 10",
    	        nativeQuery = true)
    	    Long countSupplyDelayMoreThan10Days(@Param("startDate") LocalDate startDate,
    	                                        @Param("endDate") LocalDate endDate);

    	    @Query(value =
    	        "SELECT COALESCE(COUNT(DISTINCT gpp.item_id), 0) " +
    	        "FROM generate_po_product gpp " +
    	        "JOIN generate_po gp ON gp.vendor_po_number = gpp.vendor_po_number " +
    	        "WHERE gp.vendor_po_date BETWEEN :startDate AND :endDate " +
    	        "AND gpp.edd_date IS NOT NULL " +
    	        "AND gpp.add_date IS NULL " +
    	        "AND (CURRENT_DATE - gpp.edd_date) > 15",
    	        nativeQuery = true)
    	    Long countSupplyDelayMoreThan15Days(@Param("startDate") LocalDate startDate,
    	                                        @Param("endDate") LocalDate endDate);

    	    // ============== EXCEPTION DELAYS - PAYMENTS ==============

    	    @Query(value = 
    	        "SELECT COALESCE(COUNT(DISTINCT po_number), 0) " +
    	        "FROM billing_po " +
    	        "WHERE invoice_date BETWEEN :startDate AND :endDate " +
    	        "AND payment_date IS NULL " +
    	        "AND (CURRENT_DATE - invoice_date) > 5",
    	        nativeQuery = true)
    	    Long countPaymentDelayMoreThan5Days(@Param("startDate") LocalDate startDate,
    	                                        @Param("endDate") LocalDate endDate);

    	    @Query(value = 
    	        "SELECT COALESCE(COUNT(DISTINCT po_number), 0) " +
    	        "FROM billing_po " +
    	        "WHERE invoice_date BETWEEN :startDate AND :endDate " +
    	        "AND payment_date IS NULL " +
    	        "AND (CURRENT_DATE - invoice_date) > 10",
    	        nativeQuery = true)
    	    Long countPaymentDelayMoreThan10Days(@Param("startDate") LocalDate startDate,
    	                                         @Param("endDate") LocalDate endDate);

    	    @Query(value = 
    	        "SELECT COALESCE(COUNT(DISTINCT po_number), 0) " +
    	        "FROM billing_po " +
    	        "WHERE invoice_date BETWEEN :startDate AND :endDate " +
    	        "AND payment_date IS NULL " +
    	        "AND (CURRENT_DATE - invoice_date) > 15",
    	        nativeQuery = true)
    	    Long countPaymentDelayMoreThan15Days(@Param("startDate") LocalDate startDate,
    	                                         @Param("endDate") LocalDate endDate);

    	    // ============== EXCEPTION DELAYS - RECEIPT OF MATERIAL ==============

    	    @Query(value =
    	        "SELECT COALESCE(COUNT(DISTINCT gp.vendor_po_number), 0) " +
    	        "FROM generate_po gp " +
    	        "LEFT JOIN delivery_challan dc ON dc.po_number = gp.po_number " +
    	        "WHERE gp.vendor_po_date BETWEEN :startDate AND :endDate " +
    	        "AND dc.po_number IS NULL " +
    	        "AND (CURRENT_DATE - gp.vendor_po_date) > 5",
    	        nativeQuery = true)
    	    Long countReceiptDelayMoreThan5Days(@Param("startDate") LocalDate startDate,
    	                                        @Param("endDate") LocalDate endDate);

    	    @Query(value =
    	        "SELECT COALESCE(COUNT(DISTINCT gp.vendor_po_number), 0) " +
    	        "FROM generate_po gp " +
    	        "LEFT JOIN delivery_challan dc ON dc.po_number = gp.po_number " +
    	        "WHERE gp.vendor_po_date BETWEEN :startDate AND :endDate " +
    	        "AND dc.po_number IS NULL " +
    	        "AND (CURRENT_DATE - gp.vendor_po_date) > 10",
    	        nativeQuery = true)
    	    Long countReceiptDelayMoreThan10Days(@Param("startDate") LocalDate startDate,
    	                                         @Param("endDate") LocalDate endDate);

    	    @Query(value =
    	        "SELECT COALESCE(COUNT(DISTINCT gp.vendor_po_number), 0) " +
    	        "FROM generate_po gp " +
    	        "LEFT JOIN delivery_challan dc ON dc.po_number = gp.po_number " +
    	        "WHERE gp.vendor_po_date BETWEEN :startDate AND :endDate " +
    	        "AND dc.po_number IS NULL " +
    	        "AND (CURRENT_DATE - gp.vendor_po_date) > 15",
    	        nativeQuery = true)
    	    Long countReceiptDelayMoreThan15Days(@Param("startDate") LocalDate startDate,
    	                                         @Param("endDate") LocalDate endDate);
}
