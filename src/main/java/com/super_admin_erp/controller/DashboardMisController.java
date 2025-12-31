package com.super_admin_erp.controller;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.super_admin_erp.config.DataSourceConfig;
import com.super_admin_erp.config.DatabaseContextHolder;
import com.super_admin_erp.dto.ExceptionDelaysDTO;
import com.super_admin_erp.model.FinancialYear;
import com.super_admin_erp.repository.AccountsRepository;
import com.super_admin_erp.repository.DashboardMisRepository;
import com.super_admin_erp.repository.EmdDepositRepository;
import com.super_admin_erp.repository.FinancialYearRepository;
import com.super_admin_erp.repository.SecurityDepositRepository;
import com.super_admin_erp.repository.VendorPoInvoiceItemRepository;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/dashboard-mis")
public class DashboardMisController  extends BaseController{
//
//
	 @Autowired
	    private DataSourceConfig dataSourceConfig;
	 
	 @Autowired
	 private DashboardMisRepository dashboardMisRepository;
	 
	 @Autowired VendorPoInvoiceItemRepository vendorPoInvoiceItemRepository;
//	
//	 
//	 @GetMapping("/get-counts-issued")
//	    public ResponseEntity<?> getCountsIssued(@RequestParam String selectedYear,String selectedYearBack,
//
//	            HttpServletRequest requestHttp) {
//	    	
//		 	System.out.println("selected year "+selectedYear);
//		 	System.out.println("selected year back"+selectedYearBack);
//	        setDatabaseContextFromHeader(requestHttp);
//	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//
////	        int received_count=dashboardMisRepository.countNoOfReceivedPO();
//	        int received_count=dashboardMisRepository.countNoOfReceivedPOByYear(selectedYear);
//	        
////	        int issued_count=dashboardMisRepository.countNoOfIssuedPO();
//	        int selectedYr=Integer.parseInt(selectedYear);
//	        int issued_count=dashboardMisRepository.countNoOfIssuedPOByYear(selectedYr);
//	        
////	        int inspected_count=dashboardMisRepository.countNoOfInspectedPO();
//	        int inspected_partial_count=dashboardMisRepository.countNoOfInspectedPartialPOByYear(selectedYr);
//	        int inspected_full_count=dashboardMisRepository.countNoOfInspectedFullPOByYear(selectedYr);
//	        
////	        int challan_count=dashboardMisRepository.countNoOfChallanPO();
//	        int challan_count=dashboardMisRepository.countNoOfChallanPOByYear(selectedYr);
//	        
//	        int supply_count=dashboardMisRepository.receivedSupplyCount();
//	        int services_count=dashboardMisRepository.receivedServicesCount();
////	        int network_count=dashboardMisRepository.receivedNetworkCount();
//	        
//	    
//	        
//	        
//	        System.out.println("issued po count"+issued_count);
//	        return ResponseEntity.ok(Map.of(
////	                "issuedPo",      referenceNo,
//	        		   "receivedCounts",    received_count,
//	        		   "issuedCounts",issued_count,
//	        		   "inspectedpartialCounts",inspected_partial_count,
//	        		   "inspectedfullCounts",inspected_full_count,
//	        		   "challansCounts",challan_count,
//	        		   "supplyCounts",supply_count,
//	        		   "servicesCounts",services_count
//	        ));
//	    }
//	 
//	 
//	 @GetMapping("/get-in-process-order-amounts")
//	    public ResponseEntity<?> getInProcessOrderAmounts(@RequestParam String year,String nextYear,
//
//	            HttpServletRequest requestHttp) {
//	    	System.out.println("XXXXXXXXXXXXXXXXXX------------X");
//		
//	        setDatabaseContextFromHeader(requestHttp);
//	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//
////	       
//	        
////	        ========================
//	        int y1=Integer.parseInt(year);
//	        int y2=Integer.parseInt(nextYear); 
//	        LocalDate fromLocalDate = LocalDate.of(y1, 4, 1);
//            LocalDate toLocalDate = LocalDate.of( y2, 3, 31);
//            Date fromDate = java.sql.Date.valueOf(fromLocalDate);
//            Date toDate = java.sql.Date.valueOf(toLocalDate);
//         // formatter
//            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
//            String fromDateStr = fromLocalDate.format(formatter); // "01-1-2022"
//            String toDateStr = toLocalDate.format(formatter);     // "01-3-2023"
//            System.out.println("From datae"+fromDate);
//            System.out.println("To datae"+toDate);
//            LocalDate parsedFromLocalDate = LocalDate.parse(fromDateStr, formatter);
//            LocalDate parsedToLocalDate = LocalDate.parse(toDateStr, formatter);
//
//            // Step 4: Convert to java.sql.Date
//            Date fromDatee = java.sql.Date.valueOf(parsedFromLocalDate);
//            Date toDateee = java.sql.Date.valueOf(parsedToLocalDate);
//            
//           Double itemTotal = dashboardMisRepository.sumItemTotalPrice(fromDate, toDate);
////            Double itemTotal = dashboardMisRepository.sumItemTotalPrice(fromDatee, toDateee);
//            Double amcTotal = dashboardMisRepository.sumAmcPrice(fromDate, toDate);
//            
//            System.out.println("item Toatl"+itemTotal);
//            System.out.println("amc total"+amcTotal);
//
//            double safeItemTotal = itemTotal != null ? itemTotal : 0.0;
//            double safeAmcTotal = amcTotal != null ? amcTotal : 0.0;
//            
//            double purchase_order_amount=safeItemTotal+safeAmcTotal;
////            ============================================================================
////            =====================================================================
//            
//            
//            // April 1st to December 31st of the selected year
//            LocalDate fromApr = LocalDate.of(Integer.parseInt(year), 4, 1);
//            LocalDate toDec = LocalDate.of(Integer.parseInt(year), 12, 31);
//
//            // January 1st to March 31st of the next year
//            LocalDate fromJan = LocalDate.of(Integer.parseInt(nextYear), 1, 1);
//            LocalDate toMar = LocalDate.of(Integer.parseInt(nextYear), 3, 31);
//            Date fromAprDate = java.sql.Date.valueOf(fromApr);
//            Date toDecDate = java.sql.Date.valueOf(toDec);
//            Date fromJanDate = java.sql.Date.valueOf(fromJan);
//            Date toMarDate = java.sql.Date.valueOf(toMar);
//            Double aprToDecTotal = dashboardMisRepository.sumTotalFromAprilToDec(fromAprDate, toDecDate);
//            Double janToMarTotal = dashboardMisRepository.sumTotalFromJanToMar(fromJanDate, toMarDate);
//
//	        double safeResult_issued_amount = (aprToDecTotal != null ? aprToDecTotal : 0.0)
//	                                          + (janToMarTotal != null ? janToMarTotal : 0.0);
//	        
//	        
//	        
//	        String startDate = year + "-04-01";
//	        String endDate = nextYear + "-03-31";
//
//	        Double totalAmountChallanDelivery = dashboardMisRepository.getChallanTotalAmountBetweenDates(startDate, endDate);
//            double safe_challanAmount=totalAmountChallanDelivery != null ? totalAmountChallanDelivery : 0.0;
//	        
//	      
//	        return ResponseEntity.ok(Map.of(
////	                "issuedPo",      referenceNo,
//	        		   "receivedAmount",    purchase_order_amount,
//	        		   "issuedAmount",safeResult_issued_amount,
//	        		   "challanAmount",safe_challanAmount
//	        		  
//	        ));
//	    }
//	 
	 
//	 commented on 10-1-2025
//	 @GetMapping("/get-counts-issued-amounts")
//	    public ResponseEntity<?> getCountsIssuedAmounts(@RequestParam String selectedYearId,String nextYear,
//	            HttpServletRequest requestHttp) {
//	
//	        setDatabaseContextFromHeader(requestHttp);
//	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//	        FinancialYear fy=financialYearRepository.findById(selectedYearId).orElse(null);
//	        System.out.println("Financial year found"+fy.getFyId());
//
//	        
//	        
//	        Double challanAmount = dashboardMisRepository.countNoOfChallanPOByYearAmount(
//	                fy.getStartDate(), fy.getEndDate());
//	        
//
//	        double safeResultChallanAmount = challanAmount != null ? challanAmount : 0.0;
////	   ================================================
//	     // 🟣 New Logic — Financial year sum of 'total' from GeneratedPoProduct
//	      
//	       
//	      
//
////            Double aprToDecTotal = dashboardMisRepository.sumTotalFromAprilToDec(fromAprDate, toDecDate);
////            Double janToMarTotal = dashboardMisRepository.sumTotalFromJanToMar(fromJanDate, toMarDate);
//
//	        Double issuedAmount = dashboardMisRepository.countNoOfIssuedPOByYearAmount(
//	                fy.getStartDate(), fy.getEndDate());
//	        double safeResult_issued_amount = issuedAmount != null ? issuedAmount : 0.0;
//	        
//	        
//	        Double receivedAmount = dashboardMisRepository.countNoOfReceivedVendorPOByYearAmount(
//	                fy.getStartDate(), fy.getEndDate());
//	        double safeResult_received_amount = issuedAmount != null ? issuedAmount : 0.0;
////	        now for distribuor challan invoice received
//	        // 🗓 Financial year date range: 01-Apr-{year} to 31-Mar-{nextYear}
//	    
//	        
//	        // 🔶 NEW: Distributed Invoice Amount
////	        Double dist_invoice_amount = dashboardMisRepository.getTotalInvoiceAmountByFinancialYear(fy.getStartDate(), fy.getEndDate());
////	        double safeResult_invoice_amount = dist_invoice_amount != null ? dist_invoice_amount : 0.0;
//
////	        VendorPoInvoice= vendorPoInvoiceItemRepository.findBy
////	        Double vendorInvoiceReceivedAmounts=
//	        
//	        
//	     // 🔷 NEW: EDD-based sum of totalPrice where addDate IS NULL
////	        Double eddBasedItemAmount = dashboardMisRepository.getTotalPriceByEddDateAndAddDateNull(fy.getStartDate(), fy.getEndDate());
////	        double distiInProcessAmount = eddBasedItemAmount != null ? eddBasedItemAmount : 0.0;
//	        double distiInProcessAmount = 00.0;
//	        
//	        return ResponseEntity.ok(Map.of(
//	        		  "issuedAmount",safeResult_issued_amount,
////	        		   "receivedAmount",    safeResult_invoice_amount,
//	        		   "receivedAmount",    safeResult_received_amount,
//	        		 
//	        		   "inProcessAmount",distiInProcessAmount
//	        ));
//	    }
	 
//	 backup 15-09-
//	 @GetMapping("/get-counts-issued-amounts")
//	    public ResponseEntity<?> getCountsIssuedAmounts(@RequestParam String selectedYearId,String nextYear,
//	            HttpServletRequest requestHttp) {
//	
//	        setDatabaseContextFromHeader(requestHttp);
//	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//	        FinancialYear fy=financialYearRepository.findById(selectedYearId).orElse(null);
//	        System.out.println("Financial year found"+fy.getFyId());
//	        
//	        
////	        int selectedYr=Integer.parseInt(year);
////	        int nextYr = Integer.parseInt(nextYear);
//
//	        
//	        
//	        
//	        
//	        Double  challan_amount=dashboardMisRepository.countNoOfChallanPOByYearAmount(fy.getStartDate(),fy.getEndDate());
//	        double safeResult_challan_amount = challan_amount != null ? challan_amount : 0.0;
//
////	   ================================================
//	     // 🟣 New Logic — Financial year sum of 'total' from GeneratedPoProduct
//	      
//	        // April 1st to December 31st of the selected year
//         LocalDate fromApr = LocalDate.of(Integer.parseInt(year), 4, 1);
//         LocalDate toDec = LocalDate.of(Integer.parseInt(year), 12, 31);
//
//         // January 1st to March 31st of the next year
//         LocalDate fromJan = LocalDate.of(Integer.parseInt(nextYear), 1, 1);
//         LocalDate toMar = LocalDate.of(Integer.parseInt(nextYear), 3, 31);
//
//         Date fromAprDate = java.sql.Date.valueOf(fromApr);
//         Date toDecDate = java.sql.Date.valueOf(toDec);
//
//         Date fromJanDate = java.sql.Date.valueOf(fromJan);
//         Date toMarDate = java.sql.Date.valueOf(toMar);
//	        
//	        
//	        
//	      
//
//         Double aprToDecTotal = dashboardMisRepository.sumTotalFromAprilToDec(fromAprDate, toDecDate);
//         Double janToMarTotal = dashboardMisRepository.sumTotalFromJanToMar(fromJanDate, toMarDate);
//
//	        double safeResult_issued_amount = (aprToDecTotal != null ? aprToDecTotal : 0.0)
//	                                          + (janToMarTotal != null ? janToMarTotal : 0.0);
//	        
//	        
////	        now for distribuor challan invoice received
//	        // 🗓 Financial year date range: 01-Apr-{year} to 31-Mar-{nextYear}
//	        LocalDate startDate = LocalDate.of(selectedYr, 4, 1);
//	        LocalDate endDate = LocalDate.of(nextYr, 3, 31);
//	        Date from = java.sql.Date.valueOf(startDate);
//	        Date to = java.sql.Date.valueOf(endDate);
//	        
//	        // 🔶 NEW: Distributed Invoice Amount
//	        Double dist_invoice_amount = dashboardMisRepository.getTotalInvoiceAmountByFinancialYear(from, to);
//	        double safeResult_invoice_amount = dist_invoice_amount != null ? dist_invoice_amount : 0.0;
//
//	        
//	        LocalDate fyStart = LocalDate.of(selectedYr, 4, 1);
//	        LocalDate fyEnd = LocalDate.of(nextYr, 3, 31);
//	        Date eddFrom = java.sql.Date.valueOf(fyStart);
//	        Date eddTo = java.sql.Date.valueOf(fyEnd);
//	     // 🔷 NEW: EDD-based sum of totalPrice where addDate IS NULL
//	        Double eddBasedItemAmount = dashboardMisRepository.getTotalPriceByEddDateAndAddDateNull(eddFrom, eddTo);
//	        double distiInProcessAmount = eddBasedItemAmount != null ? eddBasedItemAmount : 0.0;
//	        
//	        return ResponseEntity.ok(Map.of(
//	        		  "issuedAmount",safeResult_issued_amount,
//	        		   "receivedAmount",    safeResult_invoice_amount,
//	        		 
//	        		   "inProcessAmount",distiInProcessAmount
//	        ));
//	    }
//	 
//	 
//	 @GetMapping("/get-order-category")
//	 public ResponseEntity<?> getOrderCategory(@RequestParam String selectedYear,String nextYear,
//			 
//			 HttpServletRequest requestHttp) {
//		 
//		 System.out.println("selected year "+selectedYear);
//		 System.out.println("selected year back"+nextYear);
//		 setDatabaseContextFromHeader(requestHttp);
//		 dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//		 DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//		 
//		 
//		 
////	        int supply=dashboardMisRepository.countNoOfSupply(selectedYear);
//		 int supply=dashboardMisRepository.countNoOfSupplyForFinancialYear(selectedYear,nextYear);
//		 
//		 
////	        int received_count=dashboardMisRepository.countNoOfReceivedPOByYear(selectedYear);
//		 
//		 int services=dashboardMisRepository.countNoOfServicesForFinancialYear(selectedYear,nextYear);
//		 System.out.println("xxx Services"+services);
////	        int issued_count=dashboardMisRepository.countNoOfIssuedPOByYear(selectedYear);
//		 
////	        int subscriptions=dashboardMisRepository.countNoOfSubscriptionForFinancialYear(selectedYear,nextYear);
////	        int subscriptions=dashboardMisRepository.countNoOfProjectForFinancialYear(selectedYear,nextYear);
//		 int project=0;
//		 
////	        int inspected_count=dashboardMisRepository.countNoOfInspectedPOByYear(selectedYear);
//		 
////	        int network=dashboardMisRepository.countNoOfNetworkForFinancialYear(selectedYear,nextYear);
//		 int network=0;
//		 
//		 
////	        int challan_count=dashboardMisRepository.countNoOfChallanPOByYear(selectedYear);
//		 
////	        int supplyAMC=dashboardMisRepository.countNoOfSupplyAMCForFinancialYear(selectedYear,nextYear);
//		 int supplyAMC=0;
//		 System.out.println("xxx supply + AMC "+supplyAMC);
//		 
//		 
//		 
//		 
//		 
//		 
//		 return ResponseEntity.ok(Map.of(
//				 "supply",    supply,
//				 "services",services,
//				 "subcription",subscriptions,
//				 "network",network,
//				 "supplyAMC",supplyAMC
//				 
//				 ));
//	 }
////	 
	 @Autowired
	 private FinancialYearRepository financialYearRepository;
	 
	 @GetMapping("/get-order-category")
	 public ResponseEntity<?> getOrderCategory(
	         @RequestParam String selectedYearId,
	         HttpServletRequest requestHttp) {

	     System.out.println("Financial year received: " + selectedYearId);

	     // Multi-Tenant DB switching
	     setDatabaseContextFromHeader(requestHttp);
	     dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
	     DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));

	     // Fetch FY
	     FinancialYear fy = financialYearRepository.findById(selectedYearId).orElse(null);
	     if (fy == null) {
	         return ResponseEntity.badRequest().body("Invalid financial year");
	     }

	     LocalDate start = fy.getStartDate();
	     LocalDate end   = fy.getEndDate();

	     System.out.println("Financial Year Start: " + start + ", End: " + end);

	     // ---- COUNTS ----
	     int productCount = dashboardMisRepository.countNoOfProductsForFinancialYear(start, end);
	     int amcCount     = dashboardMisRepository.countNoOfServicesForFinancialYear(start, end);
	     int projectCount = dashboardMisRepository.countNoOfProjectForFinancialYear(start, end);

	     // ---- SUMS (null-safe) ----
	     Double productSumObj = dashboardMisRepository.sumofTotalAmtWithTaxProduct(start, end);
	     Double amcSumObj     = dashboardMisRepository.sumofTotalAmtWithTaxAMC(start, end);
	     Double projectSumObj = dashboardMisRepository.sumofTotalAmtWithTaxProject(start, end);

	     double productSum = (productSumObj == null) ? 0.0 : productSumObj;
	     double amcSum     = (amcSumObj == null) ? 0.0 : amcSumObj;
	     double projectSum = (projectSumObj == null) ? 0.0 : projectSumObj;

	     System.out.println("PRODUCT SUM = " + productSum);
	     System.out.println("AMC SUM     = " + amcSum);
	     System.out.println("PROJECT SUM = " + projectSum);

	     // FINAL RESPONSE
	     return ResponseEntity.ok(Map.of(
	         "products", productCount,
	         "services", amcCount,
	         "project", projectCount,

	         "productSum", productSum,
	         "amcSum", amcSum,
	         "projectSum", projectSum
	     ));
	 }

//	 
//	 
//	 /* ───── PO counts per month (one calendar year) ───── */
//	    @GetMapping("/po-monthly")
//	    public ResponseEntity<?> poMonthly(@RequestParam int year,
//	    		HttpServletRequest requestHttp) {
//
//	    	 setDatabaseContextFromHeader(requestHttp);
//		        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//		        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//		        System.out.println("Year"+year);
//		        
//	        List<MonthCount> raw = dashboardMisRepository.poPerMonth(year);
//
//	        /* build full 12‑month map with zero‑padding */
//	        Map<String, Long> result = IntStream.rangeClosed(1, 12)
//	                .mapToObj(m -> YearMonth.of(year, m).toString())   // "2025-01"
//	                .collect(Collectors.toMap(m -> m, m -> 0L, (a, b) -> a,
//	                                           LinkedHashMap::new));
//
//	        raw.forEach(mc -> result.put(mc.getMonth(), mc.getCnt()));
//
//	        return ResponseEntity.ok(result);   // {"2025-01":3,"2025-02":0,…}
//	    }
//	    
//	    @GetMapping("/po-monthly-amount")
//	    public ResponseEntity<?> poMonthlyAmount(@RequestParam int year,
//	    		 @RequestParam(defaultValue = "product") String type,
//	    		HttpServletRequest requestHttp) {
//
//	    	 setDatabaseContextFromHeader(requestHttp);
//		        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//		        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//
//		        LocalDate from = LocalDate.of(year, 1, 1);
//		        LocalDate to   = LocalDate.of(year, 12, 31);
//
//		        List<MonthAmount> raw = "service".equalsIgnoreCase(type)
//		                ? dashboardMisRepository.serviceAmountPerMonth(from, to)
//		                : dashboardMisRepository.productAmountPerMonth(from, to);
//
//		        /* pad missing months with BigDecimal.ZERO exactly like before */
//		        Map<String, BigDecimal> result = IntStream.rangeClosed(1, 12)
//		            .mapToObj(m -> YearMonth.of(year, m).toString())
//		            .collect(Collectors.toMap(m -> m, m -> BigDecimal.ZERO,
//		                                      (a, b) -> a, LinkedHashMap::new));
//
//		        raw.forEach(ma -> result.put(ma.getMonth(), ma.getAmt()));
//
//		        return ResponseEntity.ok(result);
//	    }
//	    
//	    
//	    
	 @GetMapping("/po-monthly-amount-financial-year")
	 public ResponseEntity<?> poMonthlyAmountFinancialYear(
	         @RequestParam String selectedYearId,
	         @RequestParam(defaultValue = "product") String type,
	         HttpServletRequest requestHttp) {

	     // Multi-tenancy
	     setDatabaseContextFromHeader(requestHttp);
	     dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
	     DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));

	     // Fetch financial year
	     FinancialYear fy = financialYearRepository.findById(selectedYearId).orElse(null);
	     if (fy == null) {
	         return ResponseEntity.badRequest().body("Invalid financial year");
	     }

	     List<Object[]> rawRows = dashboardMisRepository.findPoAmountsByMonth(
	             fy.getStartDate(), fy.getEndDate());

	     Map<Integer, Double> monthAmounts = new LinkedHashMap<>();

	     for (Object[] row : rawRows) {
	         if (row == null || row.length < 2) continue;

	         // ----------- FIX: SAFE MONTH NUMBER PARSE -----------
	         Integer month = null;
	         if (row[0] instanceof BigDecimal) {
	             month = ((BigDecimal) row[0]).intValue();
	         } else if (row[0] instanceof Number) {
	             month = ((Number) row[0]).intValue();
	         }

	         if (month == null) continue;

	         // ----------- FIX: SAFE AMOUNT PARSE -----------
	         double amount = 0.0;
	         if (row[1] instanceof BigDecimal) {
	             amount = ((BigDecimal) row[1]).doubleValue();
	         } else if (row[1] instanceof Number) {
	             amount = ((Number) row[1]).doubleValue();
	         } else if (row[1] != null) {
	             try {
	                 amount = Double.parseDouble(row[1].toString());
	             } catch (Exception ignored) {}
	         }

	         monthAmounts.put(month, amount);
	     }

	     // Final output Apr → Mar
	     int[] monthsAprToMar = {4,5,6,7,8,9,10,11,12,1,2,3};

	     List<Map<String, Object>> finalResponse = new ArrayList<>();
	     for (int m : monthsAprToMar) {
	         finalResponse.add(Map.of(
	                 "month", m,
	                 "totalAmount", monthAmounts.getOrDefault(m, 0.0)
	         ));
	     }

	     return ResponseEntity.ok(finalResponse);
	 }

	    
//	    @GetMapping("/po-amounts-by-month-fy")
//	    public List<MonthAmount> getPoAmountsByMonth(
//	            @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
//	            @RequestParam("endDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
//
//	        List<Object[]> results = dashboardMisRepository.findPoAmountsByMonth(startDate, endDate);
//
//	        return results.stream()
//	                .map(obj -> new MonthAmountDto(
//	                        ((Number) obj[0]).intValue(),   // month
//	                        ((Number) obj[1]).doubleValue() // totalAmount
//	                ))
//	                .toList();
//	    }
//	    
//	    @GetMapping("/po-monthly-amount-financial-year-remaining-months")
//	    public ResponseEntity<?> poMonthlyAmountFinancialYearRemainingMonths(@RequestParam int nextyear,
//	    		 @RequestParam(defaultValue = "product") String type,
//	    		HttpServletRequest requestHttp) {
//
//	    	 setDatabaseContextFromHeader(requestHttp);
//		        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//		        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//
//		        LocalDate from = LocalDate.of(nextyear, 1, 1);
//		        LocalDate to   = LocalDate.of(nextyear, 3, 31);
//
//		        List<MonthAmount> raw = "service".equalsIgnoreCase(type)
//		                ? dashboardMisRepository.serviceAmountPerMonth(from, to)
//		                : dashboardMisRepository.productAmountPerMonth(from, to);
//
//		        /* pad missing months with BigDecimal.ZERO exactly like before */
//		        Map<String, BigDecimal> result = IntStream.rangeClosed(1, 3)
//		            .mapToObj(m -> YearMonth.of(nextyear, m).toString())
//		            .collect(Collectors.toMap(m -> m, m -> BigDecimal.ZERO,
//		                                      (a, b) -> a, LinkedHashMap::new));
//
//		        raw.forEach(ma -> result.put(ma.getMonth(), ma.getAmt()));
//
//		        return ResponseEntity.ok(result);
//	    }
//	    
//	    
	    @GetMapping("/po-monthly-counts-financial-year")
//	    public ResponseEntity<?> poMonthlyCounts(@RequestParam int year,
	    		public ResponseEntity<?> poMonthlyCounts(@RequestParam String selectedYearId,
	    		HttpServletRequest requestHttp) {
	    	
	    	System.out.println("getting at at at /po-monthly-counts-financial-year");
	    	 
	    	 setDatabaseContextFromHeader(requestHttp);
		        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
		        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
		        FinancialYear fy=financialYearRepository.findById(selectedYearId).orElse(null);
//		        System.out.println("Year"+year);
		    
//		        fy.getStartDate(),fy.getEndDate()
//	        List<MonthCount> raw = dashboardMisRepository.poPerMonth(year);

	        /* build full 12‑month map with zero‑padding */
//	        Map<String, Long> result = IntStream.rangeClosed(3, 12)
//	                .mapToObj(m -> YearMonth.of(year, m).toString())   // "2025-01"
//	                .collect(Collectors.toMap(m -> m, m -> 0L, (a, b) -> a,
//	                                           LinkedHashMap::new));
//
//	        raw.forEach(mc -> result.put(mc.getMonth(), mc.getCnt()));

//	        return ResponseEntity.ok(result);   // {"2025-01":3,"2025-02":0,…}
		        
		        
		        
		        
		        // fetch raw counts
		        List<Object[]> raw = dashboardMisRepository.findPoCountsByMonth(
		                fy.getStartDate(), fy.getEndDate());

		     // map month → count
		        Map<Integer, Long> monthCounts = new HashMap<>();
		        for (Object[] row : raw) {
		            Integer month = (Integer) row[0];
		            Long count = (Long) row[1];
		            monthCounts.put(month, count);
		        }
		     // build response for April → March
		        List<MonthCount> result = new ArrayList<>();
		        LocalDate start = fy.getStartDate();
		        for (int i = 0; i < 12; i++) {
		            int month = start.plusMonths(i).getMonthValue();
		            result.add(new MonthCount(month, monthCounts.getOrDefault(month, 0L)));
		        }

		        return ResponseEntity.ok(result);
		        
		        
	    }
//	    @GetMapping("/po-monthly-counts-financial-year-remaining-months")
//	    public ResponseEntity<?> poMonthlyCountsRemainingMonths(@RequestParam int previousYearNext,
//	    		HttpServletRequest requestHttp) {
//
//	    	 setDatabaseContextFromHeader(requestHttp);
//		        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//		        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//		        System.out.println("Year"+previousYearNext);
//		        
//	        List<MonthCount> raw = dashboardMisRepository.poPerMonth(previousYearNext);
//
//	        /* build full 12‑month map with zero‑padding */
//	        Map<String, Long> result = IntStream.rangeClosed(1, 3)
//	                .mapToObj(m -> YearMonth.of(previousYearNext, m).toString())   // "2025-01"
//	                .collect(Collectors.toMap(m -> m, m -> 0L, (a, b) -> a,
//	                                           LinkedHashMap::new));
//
//	        raw.forEach(mc -> result.put(mc.getMonth(), mc.getCnt()));
//
//	        return ResponseEntity.ok(result);   // {"2025-01":3,"2025-02":0,…}
//	    }
//	    
//	    
//	    
//	    @GetMapping("/edd-upcoming")
//	    public ResponseEntity<?> getUpcomingEddItems(HttpServletRequest requestHttp) {
//
//	        setDatabaseContextFromHeader(requestHttp);
//	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//	        // Date Range: today to next 7 days
//	        LocalDate today = LocalDate.now();
//	        LocalDate nextWeek = today.plusDays(7);
//
//	        Date start = java.sql.Date.valueOf(today);
//	        Date end = java.sql.Date.valueOf(nextWeek);
//
//	        List<PoEddItemDTO> upcomingItems = dashboardMisRepository.findItemsWithEddDateBetween(start, end);
//
//	        return ResponseEntity.ok(upcomingItems);
//	    }
//	    
//	    
////	    @GetMapping("/items-inspection-partial")
////	    public ResponseEntity<?> getItemsWithPartialInspection(HttpServletRequest requestHttp) {
////
////	        setDatabaseContextFromHeader(requestHttp);
////	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
////	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
////
////	        List<PartialInspectionItemDTOMIS> items = dashboardMisRepository.findPartialInspectionItemDetails();
////
////	        return ResponseEntity.ok(items);
////	    }
//	    
//	    
//	    @Autowired
//	    private InspectionRepository inspectionRepository;
//	    
//	    @Autowired
//	    private GeneratePoProductRepository generatedPoProductRepository;
//	    
//	    @Autowired
//	    private PurchaseOrderRepository purchaseOrderRepository;
//	    
//	    
//	    @GetMapping("/partial-inspection-summary")
//	    public ResponseEntity<?> getPartialInspectionSummary(HttpServletRequest requestHttp) {
//	    	
//	    	System.out.println("Paatial inspection summary getting inside");
//
//	        setDatabaseContextFromHeader(requestHttp);
//	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//	        List<GeneratedPoProduct> partialProducts = generatedPoProductRepository.findByInspectionStatus("Partial");
//	        List<PartialInspectionSummaryDTOMIS> responseList = new ArrayList<>();
//
//	        for (GeneratedPoProduct gpo : partialProducts) {
//	            String gemPo = gpo.getGemPo();
//	            PurchaseOrder po = purchaseOrderRepository.findByPoNumber(gemPo).orElse(null);
//
//	            if (po == null) continue;
//
//	            String poType = po.getPoType();
//	            String orgName = po.getOrgName();
//	            String poNumber = po.getPoNumber();
//
//	            int numberOfItems = 0;
//	            int quantityOrdered = 0;
//	            double orderValue = 0.0;
//
//	            if (poType.equalsIgnoreCase("Product") || poType.equalsIgnoreCase("Product+AMC")) {
//	                for (PoItem item : po.getProductDetails()) {
//	                    try {
////	                        quantityOrdered += Integer.parseInt(item.getQuantity());
//	                        quantityOrdered += safeParseInt(item.getQuantity());
////	                        orderValue += Double.parseDouble(item.getTotalPrice());
//	                        orderValue += safeParseDouble(item.getTotalPrice());
//	                        numberOfItems++;
//	                    } catch (Exception ignored) {}
//	                }
//	            }
//
//	            if (poType.equalsIgnoreCase("AMC") || poType.equalsIgnoreCase("Product+AMC")) {
//	                for (PoItemAmc amc : po.getAmcDetails()) {
//	                    try {
////	                        int qty = Integer.parseInt(amc.getQuantity());
//	                        int qty = safeParseInt(amc.getQuantity());
////	                        double price = Double.parseDouble(amc.getUnitPrice());
//	                        double price = safeParseDouble(amc.getUnitPrice());
//	                        quantityOrdered += qty;
//	                        orderValue += qty * price;
//	                        numberOfItems++;
//	                    } catch (Exception ignored) {}
//	                }
//	            }
//
//	            responseList.add(new PartialInspectionSummaryDTOMIS(
//	                    poNumber,
//	                    orgName,
//	                    numberOfItems,
//	                    quantityOrdered,
//	                    orderValue
//	            ));
//	        }
//
//	        return ResponseEntity.ok(responseList);
//	    }
//	    
//	 // Utility method to safely parse double from comma-separated strings
//	    private double safeParseDouble(String str) {
//	        try {
//	            return Double.parseDouble(str.replace(",", "").trim());
//	        } catch (Exception e) {
//	            return 0.0;
//	        }
//	    }
//
//	    private int safeParseInt(String str) {
//	        try {
//	            return Integer.parseInt(str.replace(",", "").trim());
//	        } catch (Exception e) {
//	            return 0;
//	        }
//	    }
	    
	    @GetMapping("/get-delivery-received-amounts")
//		 public ResponseEntity<?> getCountsIssuedAmounts(@RequestParam String selectedYearId, String nextYear,
				 public ResponseEntity<?> getCountsDeliveryAmount(@RequestParam String selectedYearId, 
		         HttpServletRequest requestHttp) {

		     setDatabaseContextFromHeader(requestHttp);
		     dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
		     DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));

		     FinancialYear fy = financialYearRepository.findById(selectedYearId).orElse(null);
		     if (fy == null) {
		         return ResponseEntity.notFound().build();
		     }
		     System.out.println("Financial year found" + fy.getFyId());
		  
		     Double deliveredAmount=dashboardMisRepository.countSumDeliveryChallanDateRange( fy.getStartDate(),fy.getEndDate()); 
		     
		
		     
		     Double receivedAmount = dashboardMisRepository.countSumReceivedPurchaseOrderByDateRange(
			         fy.getStartDate(), 
			         fy.getEndDate()
			     );
		     
	
		     
		     double safeDeliveredAmount = deliveredAmount != null ? deliveredAmount : 0;
		     double safeReceivedAmount = receivedAmount != null ? receivedAmount : 0;
		 
		     return ResponseEntity.ok(Map.of(
		    		
		    		 "deliveredAmount", safeDeliveredAmount,    
		    		 
		    	
		    		 "receivedAmount", safeReceivedAmount  
		    
		    		 ));
		 }
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    @GetMapping("/get-counts-issued-amounts")
//		 public ResponseEntity<?> getCountsIssuedAmounts(@RequestParam String selectedYearId, String nextYear,
				 public ResponseEntity<?> getCountsIssuedAmounts(@RequestParam String selectedYearId, 
		         HttpServletRequest requestHttp) {

		     setDatabaseContextFromHeader(requestHttp);
		     dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
		     DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));

		     FinancialYear fy = financialYearRepository.findById(selectedYearId).orElse(null);
		     if (fy == null) {
		         return ResponseEntity.notFound().build();
		     }
		     System.out.println("Financial year found" + fy.getFyId());
		     
		     // --- 🛑 UPDATED LOGIC: Mixed Filtering 🛑 ---
		     
		     // 1. Get Placed Count (Orders Generated)
		     // FIX: Use the Financial Year ID (selectedYearId) for precise matching on the GeneratePo table.
		     // This assumes you have implemented: dashboardMisRepository.countGeneratedPosByFyId(String fyId)
		     
		     
//		     Long issuedCounts = dashboardMisRepository.countGeneratedPosByFyId(selectedYearId); 

		     
//		     Double issuedAmount=dashboardMisRepository.countSumGeneratedPosByFyId(selectedYearId); 
		     Double issuedAmount=dashboardMisRepository.countSumGeneratedPosByDateRange( fy.getStartDate(),fy.getEndDate()); 
		     
		     // 2. Get Received Count (Invoices Received)
		     // KEEP: Use the Date Range for the VendorPoInvoice table, as it lacks a direct fy_id link.
		     
		     
//		     Long receivedCounts = dashboardMisRepository.countReceivedInvoicesByDateRange(
//		         fy.getStartDate(), 
//		         fy.getEndDate()
//		     );
		     
		     Double receivedAmount = dashboardMisRepository.countSumReceivedPurchaseOrderByDateRange(
			         fy.getStartDate(), 
			         fy.getEndDate()
			     );
		     
		     // Null check and assignment 
//		     Long safeIssuedCounts = issuedCounts != null ? issuedCounts : 0L;
//		     Long safeReceivedCounts = receivedCounts != null ? receivedCounts : 0L;
		     
		     
		     double safeIssuedAmount = issuedAmount != null ? issuedAmount : 0;
		     double safeReceivedAmount = receivedAmount != null ? receivedAmount : 0;
		     
		     
		     // ----------------------------------------------------
		     
		     // Placeholder for the third slice (if still needed, otherwise set to 0)
		     Long distiInProcessCount = 0L; 
		     
		     // Return the counts to the frontend using the established keys
//		     return ResponseEntity.ok(Map.of(
//		           // Placed PO Count (Yellow slice)
//		           "issuedAmount", safeIssuedCounts,    
//		           
//		           // Received Invoice Count (Blue slice)
//		           "receivedAmount", safeReceivedCounts,  
//		           
//		           // Third slice placeholder
//		           "inProcessAmount", distiInProcessCount 
//		     ));
		     return ResponseEntity.ok(Map.of(
		    		 // Placed PO Count (Yellow slice)
		    		 "issuedAmount", safeIssuedAmount,    
		    		 
		    		 // Received Invoice Count (Blue slice)
		    		 "receivedAmount", safeReceivedAmount  
		    		 
		    		 // Third slice placeholder
//		    		 "inProcessAmount", distiInProcessCount 
		    		 ));
		 }
	    
	    
	    @GetMapping("/get-amounts-issued-delivered")
	    public ResponseEntity<?> getAmountsIssuedDelivered(@RequestParam String selectedYearId, String nextYear,
	            HttpServletRequest requestHttp) {

	        // --- Database Context Setup ---
	        setDatabaseContextFromHeader(requestHttp);
	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));

	        FinancialYear fy = financialYearRepository.findById(selectedYearId).orElse(null);
	        if (fy == null) {
	            return ResponseEntity.notFound().build();
	        }
	        
	        // Get the start and end dates from the FinancialYear model
	        java.time.LocalDate startDate = fy.getStartDate();
	        java.time.LocalDate endDate = fy.getEndDate();
	        
	        // --- 🛑 LOGIC FOR PIE CHART 2 (AMOUNT SUMS) 🛑 ---
	        
	        // 1. Get Issued/Placed Amount (GeneratePo.total) - NOW FILTERED BY DATE
	        Double issuedAmount = dashboardMisRepository.sumIssuedPoAmountByDateRange(startDate, endDate); 

	        // 2. Get Delivered Amount (DeliveryChallan.enteredAmount) - FILTERED BY DATE
	        Double deliveredAmount = dashboardMisRepository.sumDeliveredChallanAmountByDateRange(startDate, endDate);
	        
	        // --- Null Check and Assignment ---
	        // SUM functions return null if no records are found.
	        Double safeIssuedAmount = issuedAmount != null ? issuedAmount : 0.0;
	        Double safeDeliveredAmount = deliveredAmount != null ? deliveredAmount : 0.0;
	        
	        // 3. Calculate Pending/In-Progress Amount (Issued - Delivered)
	        Double inProcessAmount = safeIssuedAmount - safeDeliveredAmount; 
	        
	        // Ensure in-process amount is not negative 
	        if (inProcessAmount < 0) {
	            inProcessAmount = 0.0;
	        }

	        // --- Return Response for Frontend ---
	        return ResponseEntity.ok(Map.of(
	              // Total amount of POs issued (from GeneratePo.total)
	              "issuedTotalAmount", safeIssuedAmount,    
	              
	              // Total amount delivered (from DeliveryChallan.enteredAmount)
	              "deliveredTotalAmount", safeDeliveredAmount,  
	              
	              // Total amount currently outstanding (Issued - Delivered)
	              "inProcessTotalAmount", inProcessAmount
	        ));
	    }
//	    [[[[[[[[[[[[[[[[[[new code]]]]]]]]]]]]]]]]]]

	    @GetMapping("/billing-monthly-amount")
	    public ResponseEntity<?> getBillingMonthlyAmount(
	            @RequestParam String selectedYearId,
	            HttpServletRequest requestHttp) {

	        // -----------------------------
	        // Multi-tenancy setup
	        // -----------------------------
	        setDatabaseContextFromHeader(requestHttp);
	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));

	        // -----------------------------
	        // Validate & fetch selected financial year
	        // -----------------------------
	        FinancialYear fy = financialYearRepository.findById(selectedYearId).orElse(null);
	        if (fy == null) {
	            return ResponseEntity.badRequest().body(Map.of("error", "Invalid financial year id"));
	        }

	        LocalDate start = fy.getStartDate();
	        LocalDate end = fy.getEndDate();

	        // -----------------------------
	        // Identify previous FY:
	        // prevFY.end_date == (currentFY.start_date - 1 day)
	        // -----------------------------
	        LocalDate expectedPrevEnd = start.minusDays(1);
	        FinancialYear prevFy = financialYearRepository.findByEndDate(expectedPrevEnd).orElse(null);

	        LocalDate prevStart = prevFy != null ? prevFy.getStartDate() : null;
	        LocalDate prevEnd = prevFy != null ? prevFy.getEndDate() : null;

	        // -----------------------------
	        // Fetch month-wise totals for current & previous FY
	        // -----------------------------
	        List<Object[]> currentRows = dashboardMisRepository.findPoAmountsByMonth(start, end);
	        List<Object[]> previousRows =
	                (prevStart != null && prevEnd != null)
	                        ? dashboardMisRepository.findPoAmountsByMonth(prevStart, prevEnd)
	                        : List.of();

	        // -----------------------------
	        // Convert result rows → Map<Integer, Double>
	        // -----------------------------
	        Map<Integer, Double> currentMap = new HashMap<>();
	        if (currentRows != null) {
	            for (Object[] row : currentRows) {
	                if (row == null || row.length < 2) continue;

	                Number monthNum = (Number) row[0];
	                Object amtObj = row[1];

	                double amt = 0.0;

	                if (amtObj instanceof Number) {
	                    amt = ((Number) amtObj).doubleValue();
	                } else if (amtObj != null) {
	                    try {
	                        amt = Double.parseDouble(amtObj.toString());
	                    } catch (Exception ignored) {}
	                }

	                currentMap.put(monthNum.intValue(), amt);
	            }
	        }

	        Map<Integer, Double> previousMap = new HashMap<>();
	        if (previousRows != null) {
	            for (Object[] row : previousRows) {
	                if (row == null || row.length < 2) continue;

	                Number monthNum = (Number) row[0];
	                Object amtObj = row[1];

	                double amt = 0.0;

	                if (amtObj instanceof Number) {
	                    amt = ((Number) amtObj).doubleValue();
	                } else if (amtObj != null) {
	                    try {
	                        amt = Double.parseDouble(amtObj.toString());
	                    } catch (Exception ignored) {}
	                }

	                previousMap.put(monthNum.intValue(), amt);
	            }
	        }

	        // -----------------------------
	        // Build response in APR → MAR order
	        // -----------------------------
	        int[] months = {4,5,6,7,8,9,10,11,12,1,2,3};
	        List<Map<String, Object>> output = new ArrayList<>();

	        for (int m : months) {
	            output.add(Map.of(
	                    "month", m,
	                    "previousYearValue", previousMap.getOrDefault(m, 0.0),
	                    "currentYearValue", currentMap.getOrDefault(m, 0.0)
	            ));
	        }

	        return ResponseEntity.ok(output);
	    }
	    
	    @Autowired
	    private EmdDepositRepository emdDepositRepository;
	    
	    @Autowired
	    private SecurityDepositRepository securityDepositRepository;

	    @GetMapping("/financial-details")
	    public ResponseEntity<?> getFinancialDetails(
	            @RequestParam String selectedYearId,
	            HttpServletRequest request) {

	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	        FinancialYear fy = financialYearRepository.findById(selectedYearId).orElse(null);
	        if (fy == null) {
	            return ResponseEntity.badRequest().body("Invalid financial year");
	        }

	        LocalDate start = fy.getStartDate();
	        LocalDate end = fy.getEndDate();

	        // ---- EMD ----
	        List<Object[]> emdList = emdDepositRepository.getEmdSummaryByDate(start, end);
	        Object[] emdRow = (!emdList.isEmpty()) ? emdList.get(0) : new Object[]{0,0};

	        long emdTotal = extractLong(emdRow[0]);
	        double emdValue = extractDouble(emdRow[1]);

	        // ---- SECURITY ----
	        List<Object[]> secList = securityDepositRepository.getSecuritySummaryByDate(start, end);
	        Object[] secRow = (!secList.isEmpty()) ? secList.get(0) : new Object[]{0,0};

	        long secTotal = extractLong(secRow[0]);
	        double secValue = extractDouble(secRow[1]);

	        Map<String, Object> response = Map.of(
	                "emd", Map.of(
	                        "total", emdTotal,
	                        "value", emdValue
	                ),
	                "security", Map.of(
	                        "total", secTotal,
	                        "value", secValue
	                )
	        );

	        return ResponseEntity.ok(response);
	    }


	    /** -------------------------------
	     *   SAFE NUMBER EXTRACTORS
	     *  ------------------------------- */
	    private long toLong(Object[] arr, int index) {
	        if (arr == null || arr.length <= index || arr[index] == null) return 0;
	        try {
	            return ((Number) arr[index]).longValue();
	        } catch (Exception e) {
	            return Long.parseLong(arr[index].toString());
	        }
	    }

	    private double toDouble(Object[] arr, int index) {
	        if (arr == null || arr.length <= index || arr[index] == null) return 0.0;
	        try {
	            return ((Number) arr[index]).doubleValue();
	        } catch (Exception e) {
	            return Double.parseDouble(arr[index].toString());
	        }
	    }

	    private long extractLong(Object obj) {
	        if (obj == null) return 0;
	        if (obj instanceof Number) return ((Number) obj).longValue();
	        if (obj instanceof Object[] arr) return extractLong(arr.length > 0 ? arr[0] : null);
	        try { return Long.parseLong(obj.toString()); } catch (Exception e) { return 0; }
	    }

	    private double extractDouble(Object obj) {
	        if (obj == null) return 0;
	        if (obj instanceof Number) return ((Number) obj).doubleValue();
	        if (obj instanceof Object[] arr) return extractDouble(arr.length > 0 ? arr[0] : null);
	        try { return Double.parseDouble(obj.toString()); } catch (Exception e) { return 0; }
	    }

	    @Autowired
	    private AccountsRepository accountsRepository;
	    
	    @GetMapping("/deductions")
	    public ResponseEntity<?> getDeductions(
	            @RequestParam String selectedYearId,
	            HttpServletRequest request) {

	        // --- Multi-tenant DB Switching ---
	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	        // --- Validate FY ---
	        FinancialYear fy = financialYearRepository.findById(selectedYearId).orElse(null);
	        if (fy == null) {
	            return ResponseEntity.badRequest().body("Invalid financial year id");
	        }

	        java.sql.Date sqlStart = java.sql.Date.valueOf(fy.getStartDate());
	        java.sql.Date sqlEnd   = java.sql.Date.valueOf(fy.getEndDate());

	        // --- FIX: Repository returns List<Object[]> NOT Object[] ---
	        List<Object[]> result = accountsRepository.getDeductionsByFinancialYear(sqlStart, sqlEnd);

	        if (result == null || result.isEmpty()) {
	            return ResponseEntity.ok(Map.of(
	                    "billed", 0,
	                    "received", 0,
	                    "tds", 0,
	                    "gstTds", 0,
	                    "others", 0
	            ));
	        }

	        Object[] row = result.get(0);

	        System.out.println("DEDUCTIONS RAW ROW = " + Arrays.deepToString(row));

	        // --- Extract all values safely ---
	        double billed   = safeDouble(row[0]);
	        double received = safeDouble(row[1]);
	        double tds      = safeDouble(row[2]);
	        double gstTds   = safeDouble(row[3]);
	        double others   = safeDouble(row[4]);

	        Map<String, Object> response = Map.of(
	                "billed", billed,
	                "received", received,
	                "tds", tds,
	                "gstTds", gstTds,
	                "others", others
	        );

	        return ResponseEntity.ok(response);
	    }



	    private double safeDouble(Object obj) {
	        if (obj == null)
	            return 0.0;

	        // Case 1: Already a Number
	        if (obj instanceof Number)
	            return ((Number) obj).doubleValue();

	        // Case 2: Nested array (PostgreSQL edge case)
	        if (obj instanceof Object[]) {
	            Object[] arr = (Object[]) obj;
	            if (arr.length > 0)
	                return safeDouble(arr[0]);
	            return 0.0;
	        }

	        // Case 3: String fallback
	        try {
	            return Double.parseDouble(obj.toString());
	        } catch (Exception ex) {
	            return 0.0;
	        }
	    }

	    // NEW OVERLOAD
	    private double safeDouble(Object[] arr, int index) {
	        if (arr == null || arr.length <= index || arr[index] == null)
	            return 0.0;

	        return safeDouble(arr[index]);   // decode whatever type it is
	    }



	    
	    @GetMapping("/get-billing-payment-pending-counts")
	    public ResponseEntity<?> getBillingPaymentPendingCounts(
	            @RequestParam String selectedYearId,
	            HttpServletRequest requestHttp) {
	        // 1. Set database context for multi-tenant support
	        setDatabaseContextFromHeader(requestHttp);
	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
	        // 2. Fetch Financial Year by ID (FY1, FY2, etc.)
	        FinancialYear fy = financialYearRepository.findById(selectedYearId).orElse(null);
	        if (fy == null) {
	            return ResponseEntity.badRequest().body("Invalid financial year");
	        }
	        // 3. Call repository methods with date range
	        Long billingPending = dashboardMisRepository.countBillingPendingByDateRange(
	            fy.getStartDate(),
	            fy.getEndDate()
	        );

	        Long paymentPending = dashboardMisRepository.countPaymentPendingByDateRange(
	            fy.getStartDate(),
	            fy.getEndDate()
	        );
	        // 4. Null safety - default to 0 if null
	        Long safeBillingPending = billingPending != null ? billingPending : 0L;
	        Long safePaymentPending = paymentPending != null ? paymentPending : 0L;
	        // 5. Return JSON response
	        return ResponseEntity.ok(Map.of(
	            "billingPendingCount", safeBillingPending,
	            "paymentPendingCount", safePaymentPending
	        ));
	    }
	    
	    
	    @GetMapping("/po-monthly-amount-linegraph")
	    public ResponseEntity<?> getLineGraphData(
	            @RequestParam String selectedYearId,
	            HttpServletRequest request) {

	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	        FinancialYear fy = financialYearRepository.findById(selectedYearId).orElse(null);
	        if (fy == null) return ResponseEntity.badRequest().body("Invalid FY");

	        // Current FY Range
	        LocalDate start = fy.getStartDate();
	        LocalDate end   = fy.getEndDate();

	        // Previous FY Range
	        FinancialYear prev = financialYearRepository.findPreviousFy(start);
	        LocalDate prevStart = (prev != null) ? prev.getStartDate() : null;
	        LocalDate prevEnd   = (prev != null) ? prev.getEndDate()   : null;

	        // Fetch data for both FYs
	        List<Object[]> currRows = dashboardMisRepository.findPoAmountsByMonth(start, end);
	        List<Object[]> prevRows = (prev != null)
	                ? dashboardMisRepository.findPoAmountsByMonth(prevStart, prevEnd)
	                : List.of();

	        Map<Integer, Double> currMap = new HashMap<>();
	        for (Object[] r : currRows) {
	            currMap.put(((Number) r[0]).intValue(), ((Number) r[1]).doubleValue());
	        }

	        Map<Integer, Double> prevMap = new HashMap<>();
	        for (Object[] r : prevRows) {
	            prevMap.put(((Number) r[0]).intValue(), ((Number) r[1]).doubleValue());
	        }

	        // Build cumulative response
	        int[] months = {4,5,6,7,8,9,10,11,12,1,2,3};
	        List<Map<String, Object>> output = new ArrayList<>();

	        double cumulativeCurr = 0;
	        double cumulativePrev = 0;

	        for (int m : months) {
	            cumulativeCurr += currMap.getOrDefault(m, 0.0);
	            cumulativePrev += prevMap.getOrDefault(m, 0.0);

	            output.add(
	                    Map.of(
	                            "month", m,
	                            "currentYearValue", cumulativeCurr,
	                            "previousYearValue", cumulativePrev
	                    )
	            );
	        }

	        return ResponseEntity.ok(output);
	    }

	  //>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>Monika2>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
	    @GetMapping("/get-vendor-orders-pending-counts")
	    public ResponseEntity<?> getVendorOrdersPendingCounts(
	            @RequestParam String selectedYearId,
	            HttpServletRequest requestHttp) {

	        System.out.println("=== Get Vendor Orders Pending Counts Started ===");

	        try {
	            // 1. Set DB
	            String dbName = requestHttp.getHeader("X-DB-Name");
	            setDatabaseContextFromHeader(requestHttp);
	            dataSourceConfig.registerNewDataSource(dbName);
	            DatabaseContextHolder.setCurrentDb(dbName);
	            System.out.println("Using Database: " + dbName);

	            // 2. Get Financial Year
	            FinancialYear fy = financialYearRepository.findById(selectedYearId).orElse(null);

	            if (fy == null) {
	                System.out.println("❌ Invalid financial year ID: " + selectedYearId);
	                return ResponseEntity.badRequest().body("Invalid financial year");
	            }

	            LocalDate start = fy.getStartDate();
	            LocalDate end = fy.getEndDate();
	            System.out.println("Financial Year: " + start + " to " + end);

	            // 3. Fetch Counts
	            Long pendingUpload = dashboardMisRepository.countPendingUploadByDateRange(start, end);
	            Long pendingDelivery = dashboardMisRepository.countPendingDeliveryByDateRange(start, end);
	            Long deliveryPending = dashboardMisRepository.countDeliveryPendingByDateRange(start, end);

	            // 4. Safe fallback (should not be needed since COALESCE added, but added as extra safety)
	            long uploadCount = pendingUpload != null ? pendingUpload : 0;
	            long deliveryCount = pendingDelivery != null ? pendingDelivery : 0;
	            long dcPendingCount = deliveryPending != null ? deliveryPending : 0;

	            System.out.println("Counts → Upload: " + uploadCount +
	                               ", Pending Delivery: " + deliveryCount +
	                               ", DC Pending: " + dcPendingCount);

	            // 5. Return response
	            Map<String, Long> response = Map.of(
	                "pendingUploadCount", uploadCount,
	                "pendingDeliveryCount", deliveryCount,
	                "deliveryPendingCount", dcPendingCount
	            );

	            System.out.println("=== Completed Successfully ===");
	            return ResponseEntity.ok(response);

	        } catch (Exception e) {
	            System.out.println("❌ ERROR in getVendorOrdersPendingCounts");
	            e.printStackTrace();
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                    .body("Error fetching vendor pending counts: " + e.getMessage());
	        }
	    }
	    
	    
//	    >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>monika 3>>>>>>>>>>>>>>>>>>>>>>>>>>>>
	    @GetMapping("/get-exception-delays")
	    public ResponseEntity<?> getExceptionDelays(
	            @RequestParam String selectedYearId,
	            HttpServletRequest requestHttp) {

	        System.out.println("=== Fetching Exception Delays for FY: " + selectedYearId + " ===");

	        try {
	            // 1. Set database context
	            setDatabaseContextFromHeader(requestHttp);
	            dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
	            DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));

	            // 2. Get Financial Year
	            FinancialYear fy = financialYearRepository.findById(selectedYearId).orElse(null);
	            if (fy == null) {
	                System.out.println("❌ Invalid financial year ID: " + selectedYearId);
	                return ResponseEntity.badRequest().body("Invalid financial year");
	            }

	            LocalDate startDate = fy.getStartDate();
	            LocalDate endDate = fy.getEndDate();
	            System.out.println("Financial Year Range: " + startDate + " to " + endDate);

	            // 3. Fetch Vendor PO Generation Delays
	            Long vendorPo5 = dashboardMisRepository.countVendorPoDelayMoreThan5Days(startDate, endDate);
	            Long vendorPo10 = dashboardMisRepository.countVendorPoDelayMoreThan10Days(startDate, endDate);
	            Long vendorPo15 = dashboardMisRepository.countVendorPoDelayMoreThan15Days(startDate, endDate);

	            // 4. Fetch Supply Delays
	            Long supply5 = dashboardMisRepository.countSupplyDelayMoreThan5Days(startDate, endDate);
	            Long supply10 = dashboardMisRepository.countSupplyDelayMoreThan10Days(startDate, endDate);
	            Long supply15 = dashboardMisRepository.countSupplyDelayMoreThan15Days(startDate, endDate);

	            // 5. Fetch Payment Delays
	            Long payment5 = dashboardMisRepository.countPaymentDelayMoreThan5Days(startDate, endDate);
	            Long payment10 = dashboardMisRepository.countPaymentDelayMoreThan10Days(startDate, endDate);
	            Long payment15 = dashboardMisRepository.countPaymentDelayMoreThan15Days(startDate, endDate);

	            // 6. Fetch Receipt Delays
	            Long receipt5 = dashboardMisRepository.countReceiptDelayMoreThan5Days(startDate, endDate);
	            Long receipt10 = dashboardMisRepository.countReceiptDelayMoreThan10Days(startDate, endDate);
	            Long receipt15 = dashboardMisRepository.countReceiptDelayMoreThan15Days(startDate, endDate);

	            // 7. Null safety - default to 0
	            ExceptionDelaysDTO dto = new ExceptionDelaysDTO(
	                vendorPo5 != null ? vendorPo5 : 0L,
	                vendorPo10 != null ? vendorPo10 : 0L,
	                vendorPo15 != null ? vendorPo15 : 0L,
	                
	                supply5 != null ? supply5 : 0L,
	                supply10 != null ? supply10 : 0L,
	                supply15 != null ? supply15 : 0L,
	                
	                payment5 != null ? payment5 : 0L,
	                payment10 != null ? payment10 : 0L,
	                payment15 != null ? payment15 : 0L,
	                
	                receipt5 != null ? receipt5 : 0L,
	                receipt10 != null ? receipt10 : 0L,
	                receipt15 != null ? receipt15 : 0L
	            );

	            System.out.println("Exception Delays DTO: " + dto);
	            System.out.println("=== Successfully Fetched Exception Delays ===");

	            return ResponseEntity.ok(dto);

	        } catch (Exception e) {
	            System.out.println("❌ ERROR in getExceptionDelays: " + e.getMessage());
	            e.printStackTrace();
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                    .body("Error fetching exception delays: " + e.getMessage());
	        }
	    }
}
