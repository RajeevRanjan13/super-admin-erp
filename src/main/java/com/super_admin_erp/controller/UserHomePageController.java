package com.super_admin_erp.controller;

import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.super_admin_erp.config.DataSourceConfig;
import com.super_admin_erp.config.DatabaseContextHolder;
import com.super_admin_erp.dto.AllPendingPosDataDto;
import com.super_admin_erp.dto.PoEddMaxEddDateDto;
import com.super_admin_erp.repository.GeneratePoProductRepository;
import com.super_admin_erp.repository.GeneratePoRepository;
import com.super_admin_erp.repository.PurchaseOrderRepository;
import com.super_admin_erp.service.HomePageService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/user-home")
public class UserHomePageController extends BaseController {

	@Autowired
    private DataSourceConfig dataSourceConfig;
	
	@Autowired
	private PurchaseOrderRepository purchaseOrderRepository;
	
	@Autowired
	private  GeneratePoRepository generatePoRepository;
	
	@Autowired
	private GeneratePoProductRepository generatePoProductRepository;
	
	
	
	@Autowired
	private HomePageService homePageService;
	
	
	@GetMapping("/total-pending-pos")
	public int getTotalPendingPos(HttpServletRequest request) {
		setDatabaseContextFromHeader(request);
    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
        int pending_counts= purchaseOrderRepository.countAllPendingPos();
        
        return pending_counts;
	}
	
	@GetMapping("/total-un-issued-pos")
	public int getTotalUnIssuedPos(HttpServletRequest request) {
		setDatabaseContextFromHeader(request);
    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
        int pending_counts_un_issued_pos= purchaseOrderRepository.countAllUnIssuedPos();
        
        return pending_counts_un_issued_pos;
	}
	@GetMapping("/total-awaiting-receipt-pos")
	public int getTotalAwaitingReceiptPos(HttpServletRequest request) {
		setDatabaseContextFromHeader(request);
    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
        int pending_counts_awaiting_receipts= purchaseOrderRepository.countAllAwaitingReceiptsPos();
        
        return pending_counts_awaiting_receipts;
	}
	@GetMapping("/total-un-challaned-receipts")
	public int getTotalUnChallanedReceiptsPos(HttpServletRequest request) {
		setDatabaseContextFromHeader(request);
    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
        int pending_counts= purchaseOrderRepository.countAllDeliveryPendingsPos();
        
        return pending_counts;
	}
	
	
	@GetMapping("/all-pending-pos-data")
	public List<AllPendingPosDataDto> getAllPendingPosDataDto(HttpServletRequest request)
	{setDatabaseContextFromHeader(request);
	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
    DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
		return purchaseOrderRepository.allPendingPosDataDtos();
		
	}
	@GetMapping("/all-completed-pos-data")
	public List<AllPendingPosDataDto> getAllCompletedPosDataDto(HttpServletRequest request)
	{setDatabaseContextFromHeader(request);
	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
    DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
		return purchaseOrderRepository.allCompletedPosDataDtos();
		
	}
	
	
	
	@GetMapping("/get-po-expiring-in-next-week")
	public List<String> getPoExpiringInNextWeek(HttpServletRequest request) {
		setDatabaseContextFromHeader(request);
    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
        List<String> po_expiring_next_week= purchaseOrderRepository.findPoNumbersExpiringNextWeek();
        
        return po_expiring_next_week;
	}
	
	@GetMapping("/get-po-expired")
	public List<String> getPoExpired(HttpServletRequest request) {
		setDatabaseContextFromHeader(request);
    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
        List<String> po_expired= purchaseOrderRepository.findPoNumbersExpired();
        
        return po_expired;
	}
	
//	@GetMapping("/get-edd-expiring-next-week")
//	public List<String> getMaxEddDateExpiringNextWeek(HttpServletRequest request) {
//	    setDatabaseContextFromHeader(request);
//	    dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	    DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//
//	    List<Object[]> results = generatePoProductRepository.findDistinctPoNumberWithMaxEddDate();
//
//	    LocalDate today = LocalDate.now();
//	    LocalDate nextWeek = today.plusDays(7);
//
//	    // filter: only POs whose max EDD falls in the next 7 days
//	    return results.stream()
//	            .filter(row -> row[1] != null)
//	            .filter(row -> {
//	                LocalDate maxEdd = ((Date) row[1]).toLocalDate();
//	                return !maxEdd.isBefore(today) && !maxEdd.isAfter(nextWeek);
//	            })
//	            .map(row -> (String) row[0]) // return only po_number
//	            .toList();
//	}
	
	@GetMapping("/get-edd-expiring-next-week")
	public List<PoEddMaxEddDateDto> getMaxEddDateExpiringNextWeek(HttpServletRequest request) {
	    setDatabaseContextFromHeader(request);
	    dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	    DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	    List<Object[]> results = generatePoProductRepository.findDistinctPoNumberWithMaxEddDate();

	    LocalDate today = LocalDate.now();
	    LocalDate nextWeek = today.plusDays(7);

	    List<PoEddMaxEddDateDto> response = results.stream()
	            .filter(row -> row[1] != null)
	            .map((Object[] row) -> {
	                String poNumber = (String) row[0];
	                LocalDate maxEdd = ((Date) row[1]).toLocalDate();
	                return new PoEddMaxEddDateDto(poNumber, maxEdd);
	            })
	            .filter(dto -> !dto.getMaxEddDate().isBefore(today) && !dto.getMaxEddDate().isAfter(nextWeek))
	            .collect(Collectors.toList());   // instead of .toList() (better compatibility)
	    
	    return response;
	}
	
	
	
//	=========DRILLDOWNS=====================
	
//	=========DRILLDOWNS Pending=====================
	 @GetMapping("/get-all-EddPendingPosData")
	 public List<Map<String, Object>> getAllEddPendingPosData( @RequestParam String poNumber, HttpServletRequest request)
    {
	     setDatabaseContextFromHeader(request);
	     dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	     DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	     System.out.println("getAllEddPendingPosData po Number"+poNumber);
	     return homePageService.getAllEddPendingPosData(poNumber);
	 }
	
	 @GetMapping("/get-all-AddPendingPosData")
	 public List<Map<String, Object>> getAllAddPendingPosData( @RequestParam String poNumber,@RequestParam String vendorPoNumber, HttpServletRequest request)
    {
	     setDatabaseContextFromHeader(request);
	     dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	     DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	     
	     System.out.println("getAllAddPendingPosData po Number"+poNumber);
	     System.out.println("getAllAddPendingPosData vendorPoNumber Number"+vendorPoNumber);
	     return homePageService.getAllAddPendingPosData(poNumber,vendorPoNumber);
	 }
	 
	 @GetMapping("/get-all-InspectionPendingPosData")
	 public List<Map<String, Object>> getAllInspectionPendingPosData( @RequestParam String vendorPoNumber, @RequestParam String invoiceNo,  HttpServletRequest request)
    {
	     setDatabaseContextFromHeader(request);
	     dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	     DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	     System.out.println("getAllInspectionPendingPosData vendorPoNumber Number"+vendorPoNumber);
	     System.out.println("getAllInspectionPendingPosData vendorPoNumber Number INVOICE NO"+invoiceNo);
	     
	     return homePageService.getAllInspectionPendingPosData(vendorPoNumber,invoiceNo);
	 }
	 
	 @GetMapping("/get-all-DcPendingPosData")
	 public List<Map<String, Object>> getAllDcPendingPosData( @RequestParam String poNumber, HttpServletRequest request)
    {
	     setDatabaseContextFromHeader(request);
	     dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	     DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	     System.out.println("getAllDcPendingPosData po Number"+poNumber);
	     return homePageService.getAllDcPendingPosData(poNumber);
	 }
//	=======================DRILDOWN Pending END===================
	 
//+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
	 
//		=======================DRILDOWN Completed Start===================	 
	 @GetMapping("/get-all-EddCompletedPosData")
	 public List<Map<String, Object>> getAllEddCompletedPosData( @RequestParam String poNumber, HttpServletRequest request)
    {
	     setDatabaseContextFromHeader(request);
	     dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	     DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	     System.out.println("getAllEddCompletedPosData po Number"+poNumber);
	     return homePageService.getAllEddCompletedPosData(poNumber);
	 }
	
	 @GetMapping("/get-all-AddCompletedPosData")
	 public List<Map<String, Object>> getAllAddCompletedPosData( @RequestParam String poNumber,@RequestParam String vendorPoNumber, HttpServletRequest request)
    {
	     setDatabaseContextFromHeader(request);
	     dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	     DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	     System.out.println("getAllAddCompletedPosData po Number"+poNumber+"vendorPoNumber"+vendorPoNumber);
	     return homePageService.getAllAddCompletedPosData(poNumber,vendorPoNumber);
	 }
	 
	 @GetMapping("/get-all-InspectionCompletedPosData")
	 public List<Map<String, Object>> getAllInspectionCompletedPosData( @RequestParam String poNumber, @RequestParam String invoiceNo, HttpServletRequest request)
    {
	     setDatabaseContextFromHeader(request);
	     dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	     DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	     System.out.println("getAllInspectionCompletedPosData po Number"+poNumber);
	     return homePageService.getAllInspectionCompletedPosData(poNumber,invoiceNo);
	 }
	 
	 @GetMapping("/get-all-DcCompletedPosData")
	 public List<Map<String, Object>> getAllDcCompletedPosData( @RequestParam String poNumber, HttpServletRequest request)
    {
	     setDatabaseContextFromHeader(request);
	     dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	     DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	     System.out.println("getAllDcCompletedPosData po Number"+poNumber);
	     return homePageService.getAllDcCompletedPosData(poNumber);
	 }
	 
	 
	 
//		=======================DRILDOWN Completed END===================		 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
//	public List<Map<String, Object>> getAlldetailAnalysisProduct(String analysisId) {
//        List<Object[]> results = analysisPoRepository.findAnalysisProductItemDetails(analysisId);
//
//        List<Map<String, Object>> detailAnalysisProductList = new ArrayList<>();
//
//        for (Object[] row : results) {
//            Map<String, Object> map = new HashMap<>();
//            map.put("itemId", row[0]);
//            map.put("description", row[1]);
//            map.put("itemType", row[2]);
//            map.put("modelNo", row[3]);
//            map.put("partNo", row[4]);
//            map.put("qty", row[5]);
//            map.put("sno", row[6]);
//            map.put("unitPrice", row[7]);
//            map.put("totalPrice", row[8]);
//            map.put("oemID", row[9]);
//            map.put("poItemId", row[10]);
//            map.put("vendorId", row[11]);
//            detailAnalysisProductList.add(map);
//        }
//
//        return detailAnalysisProductList;
//    }
	
}
