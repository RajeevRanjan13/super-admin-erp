package com.super_admin_erp.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.super_admin_erp.dto.AllPendingPosDataDto;
import com.super_admin_erp.dto.PoAnalysisFetchPoOrderDTO;
import com.super_admin_erp.dto.PurchaseOrderReportRow;
import com.super_admin_erp.interfaces.PoNumberWithTypeQuery;
import com.super_admin_erp.model.CustomerOfficeMaster;
import com.super_admin_erp.model.PoItem;
import com.super_admin_erp.model.PurchaseOrder;

public interface PurchaseOrderRepository extends JpaRepository<PurchaseOrder, String>, JpaSpecificationExecutor<PurchaseOrder> {
	
//	PurchaseOrder findByPoNumber(String poNumber);
	
	 @Query("SELECT COALESCE(MAX(p.id), 0) FROM PurchaseOrder p")
	    Long findMaxId();
	 
	 @Query("SELECT p.poType from PurchaseOrder p where p.poNumber = :poNumber")
	 String getTypeByPoNumber(@Param("poNumber")  String poNumber);
	
	 
	@Query("SELECT p.poNumber FROM PurchaseOrder p")
	List<String> findAllPoNumbers();
	
	@Query("SELECT p.poNumber as poNumber, p.poType as type FROM PurchaseOrder p where p.status='S'")
	List<PoNumberWithTypeQuery> findAllPoNumbersWithType();
	

//	Optional<PurchaseOrder> findByPoNumber(String gemPo);
	
	@Query("SELECT p.poNumber FROM PurchaseOrder p where poType='Product' or poType='Product+AMC'")
	List<String> findPoNumbersProduct();
	


	
	@Query(value = """
		    SELECT DISTINCT po.po_number
		    FROM purchase_order po
		    WHERE po.po_type IN ('Product', 'Project')
		      AND (
		        NOT EXISTS (
		            SELECT 1
		            FROM product_item_line_bifurcation bif
		            WHERE bif.po_number = po.po_number
		        )
		        OR EXISTS (
		            SELECT 1
		            FROM po_item poi
		            WHERE poi.po_number = po.po_number
		              AND NOT EXISTS (
		                  SELECT 1
		                  FROM product_item_line_bifurcation bif2
		                  WHERE bif2.po_number = po.ponumber
		                    AND bif2.sno = poi.sno
		              )
		        )
		      )
		    """, nativeQuery = true)
		List<String> findPoNumbersProductAnalysed();
	
	
	@Query("SELECT p.poNumber FROM PurchaseOrder p where poType='AMC' or poType='Project'")
	List<String> findPoNumbersAmc();
	
	Optional<PurchaseOrder> findByPoNumber(String poNumber);
//	Optional<PurchaseOrder>	findByOrgMinistry(String organisationMinistry);
	
	
	
	
//	   @Query("SELECT po FROM PurchaseOrder po WHERE " +
//	            "(:poNumber IS NULL OR LOWER(po.poNumber) LIKE LOWER(CONCAT('%', :poNumber, '%'))) AND " +
//	            "(:itemName IS NULL OR LOWER(po.itemName) LIKE LOWER(CONCAT('%', :itemName, '%'))) AND " +
//	            "(:buyerName IS NULL OR LOWER(po.buyerName) LIKE LOWER(CONCAT('%', :buyerName, '%'))) AND " +
//	            "(:fromDate IS NULL OR po.poDate >= :fromDate) AND " +
//	            "(:toDate IS NULL OR po.poDate <= :toDate)")
//	   List<PurchaseOrder> searchPurchaseOrders(
//	            @Param("poNumber") String poNumber,
//	            @Param("itemName") String itemName,
//	            @Param("buyerName") String buyerName,
//	            @Param("fromDate") LocalDate fromDate,
//	            @Param("toDate") LocalDate toDate
//	    );
	
	
	
	@Query("SELECT po FROM PoItem po " +
		       "WHERE (:poNumber IS NULL OR LOWER(po.purchaseOrder.poNumber) LIKE LOWER(CONCAT('%', :poNumber, '%')))")
		List<PoItem> searchPurchaseOrders(
		        @Param("poNumber") String poNumber,
		        @Param("itemName") String itemName,
		        @Param("buyerName") String buyerName
		);
	
	
//	@Query("SELECT po FROM PurchaseOrderItem po " +
//			"WHERE (:poNumber IS NULL OR LOWER(po.purchaseOrder.poNumber) LIKE LOWER(CONCAT('%', :poNumber, '%'))) OR " +
//			"(:itemName IS NULL OR LOWER(po.productName) LIKE LOWER(CONCAT('%', :itemName, '%'))) OR " +
//			"(:buyerName IS NULL OR LOWER(po.purchaseOrder.buyerDesg) LIKE LOWER(CONCAT('%', :buyerName, '%')))")
//	List<PurchaseOrderItem> searchPurchaseOrders(
//			@Param("poNumber") String poNumber,
//			@Param("itemName") String itemName,
//			@Param("buyerName") String buyerName
//			);
	
	
	
	

	boolean existsByBidNo(String bidNo);
	boolean existsByPoNumber(String poNumber);
	boolean existsByRfpNo(String rfpNo);
	
	
	
//	  @Query("""
//		        SELECT DISTINCT new com.super_admin_erp.dto.PurchaseOrderReportRow(
//		            po.poNumber, po.poDate,
//		            c.customerName, c.customerDepartment, c.customerType,
//		            po.poType, po.rfpUploadPath, po.bidUploadPath, po.poUploadPath
//		        )
//		        FROM PurchaseOrder po
//		        LEFT JOIN po.customer c
//		        LEFT JOIN po.productDetails pd
//		        LEFT JOIN po.amcDetails ad
//		        LEFT JOIN po.poConsignee pc
//		        WHERE (:startDate IS NULL OR :endDate IS NULL OR po.poDate BETWEEN :startDate AND :endDate)
//		          AND (:poNumber IS NULL OR LOWER(po.poNumber) LIKE LOWER(CONCAT('%', :poNumber, '%')))
//		          AND (:customerName IS NULL OR LOWER(c.customerName) LIKE LOWER(CONCAT('%', :customerName, '%')))
//		          AND (:customerDepartment IS NULL OR LOWER(c.customerDepartment) LIKE LOWER(CONCAT('%', :customerDepartment, '%')))
//		          AND (:customerType IS NULL OR LOWER(c.customerType) LIKE LOWER(CONCAT('%', :customerType, '%')))
//		          AND (:poType IS NULL OR LOWER(po.poType) LIKE LOWER(CONCAT('%', :poType, '%')))
//		          AND (
//		               :itemDescription IS NULL
//		               OR LOWER(pd.description) LIKE LOWER(CONCAT('%', :itemDescription, '%'))
//		          )
//		          AND (
//		               :amcDescription IS NULL
//		               OR LOWER(ad.description) LIKE LOWER(CONCAT('%', :amcDescription, '%'))
//		          )
//		          AND (
//		               :consigneeName IS NULL
//		               OR LOWER(pc.consigneeName) LIKE LOWER(CONCAT('%', :consigneeName, '%'))
//		          )
//		        ORDER BY po.poDate DESC
//		    """)
//		    List<PurchaseOrderReportRow> searchReport(
//		            @Param("startDate") LocalDate startDate,
//		            @Param("endDate") LocalDate endDate,
//		            @Param("poNumber") String poNumber,
//		            @Param("customerName") String customerName,
//		            @Param("customerDepartment") String customerDepartment,
//		            @Param("customerType") String customerType,
//		            @Param("poType") String poType,
//		            @Param("itemDescription") String itemDescription,
//		            @Param("amcDescription") String amcDescription,
//		            @Param("consigneeName") String consigneeName
//		    );
	
//	 @Query("""
//		        SELECT DISTINCT new com.super_admin_erp.dto.PurchaseOrderReportRow(
//		            po.poNumber, po.poDate,
//		            c.customerName, c.customerDepartment, c.customerType,
//		            po.poType, po.rfpUploadPath, po.bidUploadPath, po.poUploadPath
//		        )
//		        FROM PurchaseOrder po
//		        LEFT JOIN po.customer c
//		        LEFT JOIN po.productDetails pd
//		        LEFT JOIN po.amcDetails ad
//		        LEFT JOIN po.poConsignee pc
//		        WHERE (:startDate IS NULL OR :endDate IS NULL OR po.poDate BETWEEN :startDate AND :endDate)
//		          AND (:poNumber IS NULL OR LOWER(po.poNumber) LIKE (CONCAT('%', :poNumber, '%')))
//		          AND (:customerName IS NULL OR LOWER(c.customerName) LIKE LOWER(CONCAT('%', :customerName, '%')))
//		          AND (:customerDepartment IS NULL OR LOWER(c.customerDepartment) LIKE LOWER(CONCAT('%', :customerDepartment, '%')))
//		          AND (:customerType IS NULL OR LOWER(c.customerType) LIKE LOWER(CONCAT('%', :customerType, '%')))
//		          AND (:poType IS NULL OR LOWER(po.poType) LIKE LOWER(CONCAT('%', :poType, '%')))
//		          AND (
//		               :itemDescription IS NULL
//		               OR LOWER(pd.description) LIKE LOWER(CONCAT('%', :itemDescription, '%'))
//		          )
//		          AND (
//		               :amcDescription IS NULL
//		               OR LOWER(ad.description) LIKE LOWER(CONCAT('%', :amcDescription, '%'))
//		          )
//		          AND (
//		               :consigneeName IS NULL
//		               OR LOWER(pc.consigneeName) LIKE LOWER(CONCAT('%', :consigneeName, '%'))
//		          )
//		        ORDER BY po.poDate DESC
//		    """)
//		    List<PurchaseOrderReportRow> searchReport(
//		            @Param("startDate") LocalDate startDate,
//		            @Param("endDate") LocalDate endDate,
//		            @Param("poNumber") String poNumber,
//		            @Param("customerName") String customerName,
//		            @Param("customerDepartment") String customerDepartment,
//		            @Param("customerType") String customerType,
//		            @Param("poType") String poType,
//		            @Param("itemDescription") String itemDescription,
//		            @Param("amcDescription") String amcDescription,
//		            @Param("consigneeName") String consigneeName
//		    );
	
	
//	@Query("""
//		    SELECT DISTINCT new com.super_admin_erp.dto.PurchaseOrderReportRow(
//		        po.poNumber, po.poDate,
//		        c.customerName, c.customerDepartment, c.customerType,
//		        po.poType, po.rfpUploadPath, po.bidUploadPath, po.poUploadPath
//		    )
//		    FROM PurchaseOrder po
//		    LEFT JOIN po.customer c
//		    LEFT JOIN po.productDetails pd
//		    LEFT JOIN po.amcDetails ad
//		    LEFT JOIN po.poConsignee pc
//		    WHERE (:startDate IS NULL OR :endDate IS NULL OR po.poDate BETWEEN :startDate AND :endDate)
//		      AND (:poNumber IS NULL OR CAST(po.poNumber AS string) LIKE (CONCAT('%', :poNumber, '%')))
//		      AND (:customerName IS NULL OR LOWER(c.customerName) LIKE (CONCAT('%', :customerName, '%')))
//		      AND (:customerDepartment IS NULL OR LOWER(c.customerDepartment) LIKE (CONCAT('%', :customerDepartment, '%')))
//		      AND (:customerType IS NULL OR LOWER(c.customerType) LIKE (CONCAT('%', :customerType, '%')))
//		      AND (:poType IS NULL OR LOWER(po.poType) LIKE LOWER(CONCAT('%', :poType, '%')))
//		      AND (:itemDescription IS NULL OR LOWER(pd.description) LIKE (CONCAT('%', :itemDescription, '%')))
//		      AND (:amcDescription IS NULL OR LOWER(ad.description) LIKE (CONCAT('%', :amcDescription, '%')))
//		      AND (:consigneeName IS NULL OR LOWER(pc.consigneeName) LIKE (CONCAT('%', :consigneeName, '%')))
//		    ORDER BY po.poDate DESC
//		""")
//		List<PurchaseOrderReportRow> searchReport(
//		        @Param("startDate") LocalDate startDate,
//		        @Param("endDate") LocalDate endDate,
//		        @Param("poNumber") String poNumber,
//		        @Param("customerName") String customerName,
//		        @Param("customerDepartment") String customerDepartment,
//		        @Param("customerType") String customerType,
//		        @Param("poType") String poType,
//		        @Param("itemDescription") String itemDescription,
//		        @Param("amcDescription") String amcDescription,
//		        @Param("consigneeName") String consigneeName
//		);
	
//	11:44AM 28-08
//	@Query("""
//		    SELECT DISTINCT new com.super_admin_erp.dto.PurchaseOrderReportRow(
//		        po.poNumber, po.poDate,
//		        c.customerName, c.customerDepartment, c.customerType,
//		        po.poType, po.rfpUploadPath, po.bidUploadPath, po.poUploadPath
//		    )
//		    FROM PurchaseOrder po
//		    LEFT JOIN po.customer c
//		    LEFT JOIN po.productDetails pd
//		    LEFT JOIN po.amcDetails ad
//		    LEFT JOIN po.poConsignee pc
//		    WHERE (:startDate IS NULL OR :endDate IS NULL OR po.poDate BETWEEN :startDate AND :endDate)
//		      AND (:poNumber IS NULL OR (po.poNumber) LIKE LOWER(CONCAT('%', :poNumber, '%')))
//		      AND (:customerName IS NULL OR (c.customerName) LIKE LOWER(CONCAT('%', :customerName, '%')))
//		      AND (:customerDepartment IS NULL OR (c.customerDepartment) LIKE LOWER(CONCAT('%', :customerDepartment, '%')))
//		      AND (:customerType IS NULL OR (c.customerType) LIKE LOWER(CONCAT('%', :customerType, '%')))
//		      AND (:poType IS NULL OR (po.poType) LIKE LOWER(CONCAT('%', :poType, '%')))
//		      AND (:itemDescription IS NULL OR (pd.description) LIKE LOWER(CONCAT('%', :itemDescription, '%')))
//		      AND (:amcDescription IS NULL OR (ad.description) LIKE LOWER(CONCAT('%', :amcDescription, '%')))
//		      AND (:consigneeName IS NULL OR (pc.consigneeName) LIKE LOWER(CONCAT('%', :consigneeName, '%')))
//		    ORDER BY po.poDate DESC
//		""")
//		List<PurchaseOrderReportRow> searchReport(
//		        @Param("startDate") LocalDate startDate,
//		        @Param("endDate") LocalDate endDate,
//		        @Param("poNumber") String poNumber,
//		        @Param("customerName") String customerName,
//		        @Param("customerDepartment") String customerDepartment,
//		        @Param("customerType") String customerType,
//		        @Param("poType") String poType,
//		        @Param("itemDescription") String itemDescription,
//		        @Param("amcDescription") String amcDescription,
//		        @Param("consigneeName") String consigneeName
//		);
	
//	11:20 PM 28-8-2025 starts
//	@Query("""
//		    SELECT DISTINCT new com.super_admin_erp.dto.PurchaseOrderReportRow(
//	        po.poNumber, po.poDate,
//		        c.customerName, c.customerDepartment, c.customerType,
//		        po.poType, po.rfpUploadPath, po.bidUploadPath, po.poUploadPath//		    )//		    FROM PurchaseOrder po//		    LEFT JOIN po.customer c//		    LEFT JOIN po.productDetails pd//		    LEFT JOIN po.amcDetails ad//		    LEFT JOIN po.poConsignee pc//		    WHERE (:startDate IS NULL OR :endDate IS NULL OR po.poDate BETWEEN :startDate AND :endDate)//		      AND (:poNumber IS NULL OR (po.poNumber) LIKE LOWER(CONCAT('%', :poNumber, '%')))//		      AND (:customerName IS NULL OR (c.customerName) LIKE LOWER(CONCAT('%', :customerName, '%')))//		      AND (:customerDepartment IS NULL OR (c.customerDepartment) LIKE LOWER(CONCAT('%', :customerDepartment, '%')))//		      AND (:customerType IS NULL OR (c.customerType) LIKE LOWER(CONCAT('%', :customerType, '%')))//		      AND (:poType IS NULL OR (po.poType) LIKE LOWER(CONCAT('%', :poType, '%')))//		      AND (:itemDescription IS NULL OR (pd.description) LIKE LOWER(CONCAT('%', :itemDescription, '%')))//		      AND (:amcDescription IS NULL OR (ad.description) LIKE LOWER(CONCAT('%', :amcDescription, '%')))//		      AND (:consigneeName IS NULL OR (pc.consigneeName) LIKE LOWER(CONCAT('%', :consigneeName, '%')))
//		    ORDER BY po.poDate DESC//		""")
//		List<PurchaseOrderReportRow> searchReport(
//		        @Param("startDate") LocalDate startDate,
//		        @Param("endDate") LocalDate endDate,
//		        @Param("poNumber") String poNumber,
//		        @Param("customerName") String customerName,
//		        @Param("customerDepartment") String customerDepartment,
//		        @Param("customerType") String customerType,
//		        @Param("poType") String poType,
//		        @Param("itemDescription") String itemDescription,
//		        @Param("amcDescription") String amcDescription,
//		        @Param("consigneeName") String consigneeName
//		);
	@Query("""
		    SELECT DISTINCT new com.super_admin_erp.dto.PurchaseOrderReportRow(
	        po.poNumber, po.poDate,
		        c.customerName, c.customerDepartment, c.customerType,
		        po.poType, po.rfpUploadPath, po.bidUploadPath, po.poUploadPath
		    )
		    FROM PurchaseOrder po
		    LEFT JOIN po.customer c
		    LEFT JOIN po.productDetails pd
		    LEFT JOIN po.amcDetails ad
		    WHERE (:startDate IS NULL OR :endDate IS NULL OR po.poDate BETWEEN :startDate AND :endDate)
		      AND (:poNumber IS NULL OR (po.poNumber) LIKE LOWER(CONCAT('%', :poNumber, '%')))
		      AND (:customerName IS NULL OR (c.customerName) LIKE LOWER(CONCAT('%', :customerName, '%')))
		      AND (:customerDepartment IS NULL OR (c.customerDepartment) LIKE LOWER(CONCAT('%', :customerDepartment, '%')))
		      AND (:customerType IS NULL OR (c.customerType) LIKE LOWER(CONCAT('%', :customerType, '%')))
		      AND (:poType IS NULL OR (po.poType) LIKE LOWER(CONCAT('%', :poType, '%')))
		      AND (:itemDescription IS NULL OR (pd.description) LIKE LOWER(CONCAT('%', :itemDescription, '%')))
		      AND (:amcDescription IS NULL OR (ad.description) LIKE LOWER(CONCAT('%', :amcDescription, '%')))
		    ORDER BY po.poDate DESC
		""")
		List<PurchaseOrderReportRow> searchReport(
		        @Param("startDate") LocalDate startDate,
		        @Param("endDate") LocalDate endDate,
		        @Param("poNumber") String poNumber,
		        @Param("customerName") String customerName,
		        @Param("customerDepartment") String customerDepartment,
		        @Param("customerType") String customerType,
		        @Param("poType") String poType,
		        @Param("itemDescription") String itemDescription,
		        @Param("amcDescription") String amcDescription
		);
//	11:20 PM 28-8-2025 ends 
	
	
	
//	
//	@Query("""
//		    SELECT DISTINCT new com.super_admin_erp.dto.PurchaseOrderReportRow(
//		        po.poNumber, po.poDate,
//		        c.customerName, c.customerDepartment, c.customerType,
//		        po.poType, po.rfpUploadPath, po.bidUploadPath, po.poUploadPath
//		    )
//		    FROM PurchaseOrder po
//		    LEFT JOIN po.customer c
//		    LEFT JOIN po.productDetails pd
//		    LEFT JOIN po.amcDetails ad
//		    LEFT JOIN po.poConsignee pc
//		    WHERE (:startDate IS NULL OR :endDate IS NULL OR po.poDate BETWEEN :startDate AND :endDate)
//		        
//		     
//		    ORDER BY po.poDate DESC
//		""")
//		List<PurchaseOrderReportRow> searchReport(
//		        @Param("startDate") LocalDate startDate,
//		        @Param("endDate") LocalDate endDate,
//		        @Param("poNumber") String poNumber,
//		        @Param("customerName") String customerName,
//		        @Param("customerDepartment") String customerDepartment,
//		        @Param("customerType") String customerType,
//		        @Param("poType") String poType,
//		        @Param("itemDescription") String itemDescription,
//		        @Param("amcDescription") String amcDescription,
//		        @Param("consigneeName") String consigneeName
//		);
	
	
	
//	@Query("""
//		    SELECT DISTINCT new com.super_admin_erp.dto.PurchaseOrderReportRow(
//		        po.poNumber, po.poDate,
//		        c.customerName, c.customerDepartment, c.customerType,
//		        po.poType, po.rfpUploadPath, po.bidUploadPath, po.poUploadPath
//		    )
//		    FROM PurchaseOrder po
//		    LEFT JOIN po.customer c
//		    LEFT JOIN po.productDetails pd
//		    LEFT JOIN po.amcDetails ad
//		    LEFT JOIN po.poConsignee pc
//		    WHERE (:startDate IS NULL OR :endDate IS NULL OR po.poDate BETWEEN :startDate AND :endDate)
//		    ORDER BY po.poDate DESC
//		""")
//		List<PurchaseOrderReportRow> searchReportFY(
//		        @Param("startDate") LocalDate startDate,
//		        @Param("endDate") LocalDate endDate
//		       
//		);
	
	@Query("""
		    SELECT DISTINCT new com.super_admin_erp.dto.PurchaseOrderReportRow(
		        po.poNumber, po.poDate,
		        c.customerName, c.customerDepartment, c.customerType,
		        po.poType, po.rfpUploadPath, po.bidUploadPath, po.poUploadPath
		    )
		    FROM PurchaseOrder po
		    LEFT JOIN po.customer c
		    LEFT JOIN po.productDetails pd
		    LEFT JOIN po.amcDetails ad
		    WHERE (:startDate IS NULL OR :endDate IS NULL OR po.poDate BETWEEN :startDate AND :endDate)
		    ORDER BY po.poDate DESC
		""")
		List<PurchaseOrderReportRow> searchReportFY(
		        @Param("startDate") LocalDate startDate,
		        @Param("endDate") LocalDate endDate
		       
		);
	
	  @Query("""
		        SELECT po 
		        FROM PurchaseOrder po
		        WHERE po.poDate BETWEEN :startDate AND :endDate
		        ORDER BY po.poDate DESC
		    """)
		    List<PurchaseOrder> findAllByFinancialYear(
		            @Param("startDate") LocalDate startDate,
		            @Param("endDate") LocalDate endDate
		    );
	  
	  
	  
	  
//	  new functions date wise fy
	  @Query("SELECT new com.super_admin_erp.dto.PurchaseOrderReportRow(" +
	           "po.poNumber, po.poDate, c.customerName, c.customerDepartment, " +
	           "c.customerType, po.poType, po.rfpUploadPath, po.bidUploadPath, po.poUploadPath) " +
	           "FROM PurchaseOrder po " +
	           "JOIN po.customer c " +
	           "WHERE po.poDate BETWEEN :startDate AND :endDate")
	    List<PurchaseOrderReportRow> findReportByPoDateFYBetween(@Param("startDate") LocalDate startDate,
	                                                           @Param("endDate") LocalDate endDate);
	  
	  
	  @Query("SELECT DISTINCT new com.super_admin_erp.dto.PurchaseOrderReportRow(" +
	           "po.poNumber, po.poDate, c.customerName, c.customerDepartment, c.customerType, " +
	           "po.poType, po.rfpUploadPath, po.bidUploadPath, po.poUploadPath) " +
	           "FROM PurchaseOrder po " +
	           "JOIN po.customer c " +
	           "LEFT JOIN po.productDetails pdi " +
	           "LEFT JOIN po.amcDetails adi " +
	           "WHERE (:poNumber IS NULL OR LOWER(po.poNumber) LIKE LOWER(CONCAT('%', :poNumber, '%'))) " +
	           "AND (:poType IS NULL OR LOWER(po.poType) LIKE LOWER(CONCAT('%', :poType, '%'))) " +
	           "AND (:startDate IS NULL OR po.poDate >= :startDate) " +
	           "AND (:endDate IS NULL OR po.poDate <= :endDate) " +
	           "AND (:customerName IS NULL OR LOWER(c.customerName) LIKE LOWER(CONCAT('%', :customerName, '%'))) " +
	           "AND (:customerDepartment IS NULL OR LOWER(c.customerDepartment) LIKE LOWER(CONCAT('%', :customerDepartment, '%'))) " +
	           "AND (:itemDescription IS NULL OR LOWER(pdi.description) LIKE LOWER(CONCAT('%', :itemDescription, '%'))) " +
	           "AND (:amcDescription IS NULL OR LOWER(adi.description) LIKE LOWER(CONCAT('%', :amcDescription, '%')))")
	    List<PurchaseOrderReportRow> searchPurchaseOrdersNewCustomerWithItems(
	            @Param("poNumber") String poNumber,
	            @Param("poType") String poType,
	            @Param("startDate") LocalDate startDate,
	            @Param("endDate") LocalDate endDate,
	            @Param("customerName") String customerName,
	            @Param("customerDepartment") String customerDepartment,
	            @Param("itemDescription") String itemDescription,
	            @Param("amcDescription") String amcDescription);
	  
	  
	  
//	  @Query("SELECT Distinct po_number from purchase_order ")
//	  List<String> findDistinctPOs();
	  
	  
//	  @Query("SELECT COUNT(p) FROM PurchaseOrder p WHERE p.status IN ('S', 'ALS', 'ALC','ES','ESAS',"
//	  		+ "'ESASIS','ESASISDS','EC','ECAS','ECAC','ECASIS','ECACIC','ECACICDS','ECASISDS')")
//	    int countAllPendingPosWORKING1();
	  
	  @Query("SELECT COUNT(p) FROM PurchaseOrder p WHERE p.status !='ECACICDC'")
		    int countAllPendingPos();
	  
//	  @Query("SELECT COUNT(p) FROM PurchaseOrder p WHERE p.status IN ('S','ALS','A')")
//	  @Query("SELECT COUNT(p) FROM PurchaseOrder p WHERE p.genStatus IN ('VS')")
	  @Query("SELECT COUNT(p) FROM PurchaseOrder p WHERE p.genStatus IS NULL")
	    int countAllUnIssuedPos();
	  
//	  @Query("SELECT COUNT(p) FROM PurchaseOrder p WHERE p.status IN ('ES', 'EC','ESAS','ECAS')")
	  @Query("SELECT COUNT(p) FROM PurchaseOrder p WHERE p.status IN ('ES','ESAS','ESASIS','ESASISDS','EC','ECAS','ECASIS','ECASISDS')")
	    int countAllAwaitingReceiptsPos();
	  
//	  @Query("SELECT COUNT(p) FROM PurchaseOrder p WHERE p.status IN ('ESASIS','ECACIC')")
	  
	  
//	  @Query("SELECT COUNT(p) FROM PurchaseOrder p WHERE p.status IN ("
//	  		+ "'ESAS','ESASIS','ESASISDS','ECAS','ECASIS','ECASISDS',"
//	  		+ "'ECAC','ECACIS','ECACISDS','ECACIS','ECACISDS','ECACIC')")
//	    int countAllDeliveryPendingsPos();
	  
	  
	  @Query("SELECT COUNT(p) FROM PurchaseOrder p WHERE p.status IN ("
		  		+ "'ESASIS','ESASISDS','ECASIS','ECASISDS',"
		  		+ "'ECACIS','ECACISDS','ECACIS','ECACISDS','ECACIC')")
		    int countAllDeliveryPendingsPos();
	  
//	  @Query(value = """
//			    SELECT 
//			    	 
//			        p.po_number AS poNumber,
//			        p.po_date AS poDate,
//			        p.po_upload_path as poUploadPath,
//			        c.customer_name as customerName,
//			        c.customer_district as customerDistrict,
//			        p.status as status
//			    FROM purchase_order p
//			    JOIN customer_master c ON p.customer_id = c.customer_id
//			    WHERE p.status IN ('S', 'ALS', 'ALC','ES','ESAS','ESASIS','EC','ECAS','ECASIS','ECAC','ECACIS','ECACIC')
//			    """, nativeQuery = true)
//			List<AllPendingPosDataDto> allPendingPosDataDtos();
	  
	  
	  @Query(value = """
			    SELECT 
			        p.po_number AS poNumber,
			        p.po_date AS poDate,
			        p.po_upload_path AS poUploadPath,
			        c.customer_name AS customerName,
			        c.customer_district AS customerDistrict,
			        
			        CASE 
			            WHEN p.status IN ('ALS','ALC') AND p.gen_status = 'VS' THEN 'VS'
			            WHEN p.status IN ('ALS','ALC') AND p.gen_status = 'VC' THEN 'VC'
			            ELSE p.status
			        END AS status

			    FROM purchase_order p
			    JOIN customer_master c ON p.customer_id = c.customer_id
			    WHERE p.status IN ('S', 'ALS', 'ALC','ES','ESAS','ESASIS','EC','ECAS','ECASIS','ECAC','ECACIS','ECACIC')
			    """, nativeQuery = true)
			List<AllPendingPosDataDto> allPendingPosDataDtosWORKING2();
	  
	  
	  
	  @Query(value = """
			    SELECT 
			        p.po_number AS poNumber,
			        p.po_date AS poDate,
			        p.po_upload_path AS poUploadPath,
			        c.customer_name AS customerName,
			        c.customer_district AS customerDistrict,
			        
			        CASE 
			            WHEN p.status IN ('ALS','ALC') AND p.gen_status = 'VS' THEN 'VS'
			            WHEN p.status IN ('ALS','ALC') AND p.gen_status = 'VC' THEN 'VC'
			            ELSE p.status
			        END AS status

			    FROM purchase_order p
			    JOIN customer_master c ON p.customer_id = c.customer_id
			    WHERE p.status !='ECACICDC'
			    """, nativeQuery = true)
			List<AllPendingPosDataDto> allPendingPosDataDtos();
	  
	  @Query(value = """
			    SELECT 
			    	 
			        p.po_number AS poNumber,
			        p.po_date AS poDate,
			        p.po_upload_path as poUploadPath,
			        c.customer_name as customerName,
			        c.customer_district as customerDistrict,
			        p.status as status
			    FROM purchase_order p
			    JOIN customer_master c ON p.customer_id = c.customer_id
			    WHERE p.status IN ('ECACICDC')
			    """, nativeQuery = true)
			List<AllPendingPosDataDto> allCompletedPosDataDtos();
	  
	  
	  @Query(value = """
	  		SELECT po_number FROM purchase_order
			 WHERE end_date BETWEEN CURRENT_DATE AND CURRENT_DATE + INTERVAL '7 days' 
	  		""",
			 nativeQuery = true
			)
			List<String> findPoNumbersExpiringNextWeek();
	  
			@Query(value = """
					SELECT po_number
					FROM purchase_order
					WHERE end_date < CURRENT_DATE
					""", nativeQuery = true)
			List<String> findPoNumbersExpired();
	  
			
			
			// new code
//			List<PoNumberWithTypeQuery> findByCustomerId(String customerId);
			
			 @Query("SELECT po.poNumber as poID, po.poNumber as poNumber " 
			         + "FROM PurchaseOrder po "
			         // Navigate to the 'customer' object, then access its ID field 'customerID'
			         + "WHERE po.customer.customerID = :customerId") 
			    List<PoNumberWithTypeQuery> findPoDetailsByCustomerId(@Param("customerId") String customerId);
			 
			 
			 
			// Get customerId (String) from PO number
			 @Query("SELECT p.customer.customerID FROM PurchaseOrder p WHERE p.poNumber = :poNumber")
			 String findCustomerIdByPoNumber(@Param("poNumber") String poNumber);

			 // Find all offices for a given customerId (String)
			 @Query("SELECT com FROM CustomerOfficeMaster com WHERE com.customerId.customerID = :customerId")
			 List<CustomerOfficeMaster> findCustomerOffices(@Param("customerId") String customerId);

}
