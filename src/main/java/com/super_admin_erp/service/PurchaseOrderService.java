package com.super_admin_erp.service;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.super_admin_erp.dto.ApiResponsePO;
import com.super_admin_erp.dto.CustomerMasterDto;
import com.super_admin_erp.dto.CustomerOfficeMasterDto;
import com.super_admin_erp.dto.ItemDetailAmcDto;
import com.super_admin_erp.dto.ItemDetailDto;
import com.super_admin_erp.dto.PoAnalysisFetchPoOrderAMCDTO;
import com.super_admin_erp.dto.PoAnalysisFetchPoOrderDTO;
import com.super_admin_erp.dto.PoAnalysisFetchPoOrderNewDto;
import com.super_admin_erp.dto.PoAnalysisUpdateFetchPoOrderNewDto;
import com.super_admin_erp.dto.PoJobWorkDto;
import com.super_admin_erp.dto.PurchaseOrderAllDto;
import com.super_admin_erp.dto.PurchaseOrderCombinedDTO;
import com.super_admin_erp.dto.PurchaseOrderDto;
import com.super_admin_erp.dto.PurchaseOrderReportRow;
import com.super_admin_erp.dto.PurchaseOrderViewDto;
import com.super_admin_erp.dto.UploadPdfResponse;
import com.super_admin_erp.exceptions.DuplicateFieldException;
import com.super_admin_erp.interfaces.PoNumberWithTypeQuery;
import com.super_admin_erp.model.CustomerMaster;
import com.super_admin_erp.model.CustomerOfficeMaster;
import com.super_admin_erp.model.MergePoItem;
import com.super_admin_erp.model.MergePoItemAmc;
import com.super_admin_erp.model.MergePurchaseOrder;
import com.super_admin_erp.model.NodalAgency;
import com.super_admin_erp.model.PoItem;
import com.super_admin_erp.model.PoItemAmc;
import com.super_admin_erp.model.PoJobWork;
import com.super_admin_erp.model.PurchaseOrder;
import com.super_admin_erp.repository.CustomerMasterRepository;
import com.super_admin_erp.repository.CustomerOfficeMasterRepository;
import com.super_admin_erp.repository.MergePurchaseOrderRepository;
import com.super_admin_erp.repository.NodalAgencyRepository;
import com.super_admin_erp.repository.PoJobWorkRepository;
import com.super_admin_erp.repository.PurchaseOrderAmcRepository;
import com.super_admin_erp.repository.PurchaseOrderItemRepository;
import com.super_admin_erp.repository.PurchaseOrderRepository;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import jakarta.transaction.Transactional;

@Service
public class PurchaseOrderService {

	@Autowired
	private PurchaseOrderRepository repo;

	@Autowired
	private MergePurchaseOrderRepository mergePurchaseOrderRepository;

	@Autowired
	private PurchaseOrderItemRepository purchaseOrderItemRepository;

	@Autowired
	private PurchaseOrderAmcRepository purchaseOrderAmcRepository;

	@Autowired
	private CustomerMasterRepository customerRepo;

	@Autowired
	private CustomerOfficeMasterRepository customerOfficeMasterRepository;

	@Autowired
	private NodalAgencyRepository nodalAgencyRepository;

//    @Autowired
//    private PurchaseOrderRepository purchaseOrderItemrepo;

	private final ModelMapper modelMapper;

	@Autowired
	public PurchaseOrderService(ModelMapper modelMapper) {
		this.modelMapper = modelMapper;
	}

	@Autowired
//    private PdfExtractionService pdfService;
	private PdfTikaExtractService pdfService;

	public Long getNextId() {
		return repo.findMaxId() + 1;
	}

	/** Fetch and map a single PO; throws 404 if not found. */
	public PurchaseOrderDto getById(String id) {
		return repo.findById(id).map(this::toDto).orElseThrow();
	}

	public PurchaseOrderDto getbyGemPo(String gemPo) {
		return repo.findByPoNumber(gemPo).map(this::toDto).orElseThrow();
	}

	@Autowired
	private ModelMapper mapper; // or whatever you use

	private PurchaseOrderDto toDto(PurchaseOrder po) {
		return mapper.map(po, PurchaseOrderDto.class);
	}

	public UploadPdfResponse processPdf(String pdfPath, String poType) throws IOException {

		PurchaseOrderDto dto = pdfService.extractDataFromPdf(pdfPath, poType);

		System.out.println("Data extracted all" + pdfService.extractDataFromPdf(pdfPath, poType));

		boolean isGem = dto.getPoNumber() != null && dto.getPoNumber().contains("GEM");

		System.out.println(isGem);
		UploadPdfResponse response = new UploadPdfResponse();
		response.setGemFile(isGem);
		response.setMessage(isGem ? "GEM File Processed" : "Not a GEM File");
		System.out.println("isGEm" + isGem);
		response.setData(isGem ? dto : null);

		return response;
	}

//	public ResponseEntity<String> savePurchaseOrder(PurchaseOrderDto dto, String poType) throws Exception {
//	public ApiResponsePO savePurchaseOrder(PurchaseOrderDto dto, String poType) throws Exception {
//		
//		PurchaseOrder entity = new PurchaseOrder();
//		
//
////	       
//        if (dto.getPoNumber() == null && dto.getPoNumber().trim().isEmpty()) {
//            
//                throw new DuplicateFieldException("PO Number cant be null");
//            
//        }
////	        
//	        if (repo.existsByPoNumber(dto.getPoNumber())) {
//	            throw new DuplicateFieldException("PO Number already exists");
//	        }
////	        if (repo.existsByRfpNo(dto.getRfpNo())) {
////	            throw new DuplicateFieldException("RFP No already exists");
////	        }
//	       
//	        
//	        if (dto.getBidNumber() != null && !dto.getBidNumber().trim().isEmpty()) {
//	            if (repo.existsByBidNumber(dto.getBidNumber())) {
//	                throw new DuplicateFieldException("Bid Number already exists");
//	            }
//	        }
//
//	        if (dto.getBidNo() != null && !dto.getBidNo().trim().isEmpty()) {
//	            if (repo.existsByBidNo(dto.getBidNo())) {
//	                throw new DuplicateFieldException("Bid No already exists");
//	            }
//	        }
//
//	        if (dto.getPoNumber() != null && !dto.getPoNumber().trim().isEmpty()) {
//	            if (repo.existsByPoNumber(dto.getPoNumber())) {
//	                throw new DuplicateFieldException("PO Number already exists");
//	            }
//	        }
//
//	        if (dto.getRfpNo() != null && !dto.getRfpNo().trim().isEmpty()) {
//	            if (repo.existsByRfpNo(dto.getRfpNo())) {
//	                throw new DuplicateFieldException("RFP No already exists");
//	            }
//	        }
//		
//		int sno_start = 1;
//
//		// Map DTO → Entity (use ModelMapper if preferred)
//		entity.setPoNumber(dto.getPoNumber());
//		// ... (set all fields)
//		entity.setPoDate(dto.getPoDate());
//		entity.setBidNumber(dto.getBidNumber());
//
//		// GEM DETAILS
//		entity.setOrganisationType(dto.getOrganisationType());
//		entity.setOrganisationMinistry(dto.getOrganisationMinistry());
//		entity.setOrganisationDepartment(dto.getOrganisationDepartment());
//		entity.setOrganisationName(dto.getOrganisationName());
//
//		// BUYER DETAILS
//		entity.setBuyerDesg(dto.getBuyerDesg());
//		entity.setBuyerContact(dto.getBuyerContact());
//		entity.setBuyerEmail(dto.getBuyerEmail());
//		entity.setBuyerGstin(dto.getBuyerGstin());
//		entity.setBuyerAddress(dto.getBuyerAddress());
//
//		// FINANCIAL APPROVAL
//		entity.setIfdConcurrence(dto.getIfdConcurrence());
//		entity.setDesgAdminApproval(dto.getDesgAdminApproval());
//		entity.setDesgFinalApproval(dto.getDesgFinalApproval());
//
//		// PAYING AUTHORITY
//		entity.setPayingRole(dto.getPayingRole());
//		entity.setPayingMode(dto.getPayingMode());
//		entity.setPayingDesg(dto.getPayingDesg());
//		entity.setPayingEmail(dto.getPayingEmail());
//		entity.setPayingGstin(dto.getPayingGstin());
//		entity.setPayingAddress(dto.getPayingAddress());
//
//		// MSME/MSE DETAILS
//		entity.setMiiStatus(dto.getMiiStatus());
//		entity.setMsmeVerified(dto.getMsmeVerified());
//		entity.setMsmeRegistrationNumber(dto.getMsmeRegistrationNumber());
//		entity.setMseSocialCategory(dto.getMseSocialCategory());
//		entity.setMseGender(dto.getMseGender());
//		entity.setMseGstin(dto.getMseGstin());
//
////        RFP BID DETAILS
//		entity.setRfpNo(dto.getRfpNo());
//		entity.setRfpDate(dto.getRfpDate());
//		entity.setRfpFileUploadPath(dto.getRfpFileUploadPath());
//
//		entity.setBidNo(dto.getBidNo());
//		entity.setBidDate(dto.getBidDate());
//		entity.setBidFileUploadPath(dto.getBidFileUploadPath());
//		
//		entity.setPoFileUploadPath(dto.getPoFileUploadPath());
//		
//		
//		System.out.println("Getting po TYPE "+dto.getPoType());
//		entity.setPoType(poType);
//
//		if (dto.getAmcDetails() != null) {
//
//			AtomicInteger sno = new AtomicInteger(1);
//			dto.getAmcDetails().forEach(p -> {
//				System.out.println("End Data: " + p.getEndDate());
//				System.out.println("Start date" + p.getStartDate());
//				System.out.println("Description " + p.getDescriptionBlock());
//				System.out.println("Quantitu " + p.getQuantity());
//			});
//
//			List<PurchaseOrderItemAmc> productList = dto.getAmcDetails().stream().map(p -> {
//				PurchaseOrderItemAmc detail = new PurchaseOrderItemAmc();
//
//				System.out.println(p);
//				detail.setSno(sno.getAndIncrement());
//				detail.setServiceStartDate(p.getStartDate());
//				detail.setServiceEndDate(p.getEndDate());
//				detail.setDescription(p.getDescriptionBlock());
//				detail.setQuantity(p.getQuantity());
//				detail.setUnitPrice(p.getCostPerEquipment());
//
//				
//				detail.setPurchaseOrder(entity); // link back to parent
////               
//
//				return detail;
////   			
//
//			}).toList();
//
//			entity.setAmcDetails(productList);
//		}
//
////        &&&&&&&&&&&&&&&&&&&&
//		if (dto.getProductDetails() != null) {
//
//			AtomicInteger sno = new AtomicInteger(1);
//			dto.getProductDetails().forEach(p -> {
//				System.out.println("Product Name: " + p.getProductName());
//				System.out.println("Catalogue Status: " + p.getCatalogueStatus());
//				System.out.println("Category Name Quadrant : " + p.getCategoryNameQaudrant());
//				System.out.println("Selling As: " + p.getSellingAs());
//				System.out.println("Tax " + p.getTax());
//				System.out.println("Tax Bifurcation" + p.getTaxBifurcation());
//				System.out.println("Unit" + p.getUnit());
//
//				System.out.println("Brand: " + p.getBrand());
//				System.out.println("Brand Type: " + p.getBrandType());
//				System.out.println("Model: " + p.getModel());
//				System.out.println("HSN Code: " + p.getHsnCode());
//				System.out.println("Quantity: " + p.getQuantity());
//				System.out.println("Unit Price: " + p.getUnitPrice());
////				System.out.println("Unit Price: " + p.getUnitprice());
//				System.out.println("Total Price: " + p.getTotalPrice());
//				System.out.println("-----");
//			});
//
//			List<PurchaseOrderItem> productList = dto.getProductDetails().stream().map(p -> {
//				PurchaseOrderItem detail = new PurchaseOrderItem();
//
//				detail.setSno(sno.getAndIncrement());
////				detail.setProductName(p.getProductName());
////				detail.setBrand(p.getBrand());
////				detail.setBrandType(p.getBrandType());
////				detail.setModel(p.getModel());
////				detail.setHsnCode(p.getHsnCode());
//				detail.setQuantity(p.getQuantity());
//				detail.setUnitPrice(p.getUnitPrice());
////				detail.setUnitPrice(p.getUnitprice());
//				detail.setTotalPrice(p.getTotalPrice());
//				detail.setDescription(p.getDescription());	
////				detail.setCatalogueStatus(p.getCatalogueStatus());
////				detail.setCategoryName(p.getCategoryNameQaudrant());
////				detail.setSellingAs(p.getSellingAs());
////				detail.setTaxBifurcation(p.getTaxBifurcation());
//				detail.setUnit(p.getUnit());
//				
//				
////				shubham new code 
//				int tot_item=Integer.parseInt(p.getQuantity());
//				detail.setTotItem(tot_item);
//				detail.setAnalyseItem(0);
//				detail.setGenItem(0);
//				detail.setAnalyseItemCheck("Pending");
//				detail.setGenItemCheck("Pending");
//				
////				shubham new code ends here
//
//				detail.setPurchaseOrder(entity); // link back to parent
////                 detail.setPoNumber(entity); // link back to parent
//
//				return detail;
////   			
//
//			}).toList();
//
//			entity.setProductDetails(productList);
//		}
//
////		if (dto.getConsigneeDetails() != null &&( poType.equalsIgnoreCase("Product") || poType.equalsIgnoreCase("Product+AMC") )) {
//			if (dto.getConsigneeDetails() != null &&( poType.equalsIgnoreCase("Product")  ) )  {
//
//			dto.getConsigneeDetails().forEach(p -> {
//				System.out.println("Consignee Detail: " + p.getConsigneeDetails());
//				System.out.println("Consignee Item	: " + p.getItem());
//				System.out.println("Consignee Lot no : " + p.getLotNo());
//				System.out.println("Consignee Quanitity: " + p.getQuantity());
//				System.out.println("Consignee Start DAte" + p.getDeliveryStartDate());
//				System.out.println("Consignee End Date" + p.getDeliveryEndDate());
//
////        	    System.out.println("Quantity: " + p.getQuantity());
//
//			});
//
//			List<PurchaseOrderItemConsignee> productList = dto.getConsigneeDetails().stream().map(p -> {
//				PurchaseOrderItemConsignee detail = new PurchaseOrderItemConsignee();
//				detail.setConsigneeDetails(p.getConsigneeDetails());
//				detail.setItem(p.getItem());
//				detail.setLotNo(p.getLotNo());
//				detail.setQuantity(p.getQuantity());
//				detail.setDeliveryStartDate(p.getDeliveryStartDate());
//				detail.setDeliveryEndDate(p.getDeliveryEndDate());
//
//				detail.setPurchaseOrder(entity); // link back to parent
////                 detail.setPoNumber(entity); // link back to parent
//				return detail;
////   
//
//			}).toList();
//
//			entity.setConsigneeDetails(productList);
//		}
//
//		if (dto.getConsigneeAmcDetails()!= null  &&( poType.equalsIgnoreCase("AMC") || poType.equalsIgnoreCase("Product+AMC") )) {
//
//			dto.getConsigneeAmcDetails().forEach(p -> {
//				System.out.println("Consignee Detail: " + p.getConsigneeDetails());
//				System.out.println("Consignee Service Detail	: " + p.getServiceDetails());
//				
//			});
//
//			List<PurchaseOrderAmcConsignee> productList = dto.getConsigneeAmcDetails().stream().map(p -> {
//				PurchaseOrderAmcConsignee detail = new PurchaseOrderAmcConsignee();
//				detail.setConsigneeDetails(p.getConsigneeDetails());
//				detail.setServiceDetails(p.getServiceDetails());
//				
//				detail.setPurchaseOrder(entity); // link back to parent
////                 detail.setPoNumber(entity); // link back to parent
//				return detail;
////   
//
//			}).toList();
//
//			entity.setConsigneeAmcDetails(productList);
//		}
//		
//		repo.save(entity);
////		return new ApiResponsePurchaseOrder(true, "Purchase Order Saved", null);
////		return ResponseEntity.ok(new ApiResponse());
//		
//		 return new ApiResponsePO(true, "Purchase Order saved");
//	}
//  above was orgnal save function commented on 23-08-2025

	@Autowired
	private PoJobWorkRepository poJobWorkRepository;

	public ApiResponsePO savePurchaseOrder(PurchaseOrderDto dto, String poType) throws Exception {

		System.out.println("Save PruchaseOrder coming inside");
//	ObjectMapper mapper = new ObjectMapper();
//    String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(dto);
//    System.out.println("DTO as JSON: " + json);

		PurchaseOrder entity = new PurchaseOrder();

//	       
		if (dto.getPoNumber() == null && dto.getPoNumber().trim().isEmpty()) {

			throw new DuplicateFieldException("PO Number cant be null");

		}
//	        
		if (repo.existsByPoNumber(dto.getPoNumber())) {
			throw new DuplicateFieldException("PO Number already exists");
		}

		if (dto.getBidNo() != null && !dto.getBidNo().trim().isEmpty()) {
			if (repo.existsByBidNo(dto.getBidNo())) {
				throw new DuplicateFieldException("Bid No already exists");
			}
		}

		if (dto.getPoNumber() != null && !dto.getPoNumber().trim().isEmpty()) {
			if (repo.existsByPoNumber(dto.getPoNumber())) {
				throw new DuplicateFieldException("PO Number already exists");
			}
		}

//	        if (dto.getRfpNo() != null && !dto.getRfpNo().trim().isEmpty()) {
//	            if (repo.existsByRfpNo(dto.getRfpNo())) {
//	                throw new DuplicateFieldException("RFP No already exists");
//	            }
//	        }

		int sno_start = 1;

		// Map DTO → Entity (use ModelMapper if preferred)
		entity.setPoNumber(dto.getPoNumber());
		entity.setPoDate(dto.getPoDate());

//        RFP BID DETAILS
		entity.setRfpNo(dto.getRfpNo());
		entity.setRfpDate(dto.getRfpDate());
		entity.setRfpUploadPath(dto.getRfpFileUploadPath());
		entity.setAllowChanges("no");

		entity.setBidNo(dto.getBidNo());
		entity.setBidDate(dto.getBidDate());
		entity.setBidUploadPath(dto.getBidFileUploadPath());

		entity.setTaxType(dto.getTaxType());
		entity.setTaxPer(Integer.parseInt(dto.getTaxPer()));
		entity.setTaxValue(Double.parseDouble(dto.getTaxValue()));
		entity.setTotAmtWithTax(Double.parseDouble(dto.getTotAmtWithTax()));

		entity.setPoUploadPath(dto.getPoFileUploadPath());
		entity.setPoType(poType);
		entity.setStartDate(dto.getStartDate());
		entity.setEndDate(dto.getEndDate());
		entity.setServiceStartDate(dto.getServiceStartDate());
		entity.setServiceEndDate(dto.getServiceEndDate());
		entity.setTotal(dto.getTotal());
		entity.setStatus("S");

//		getting customer id for po-order starts here
		if (dto.getCustomerDetails() != null) {
//        	 CustomerMasterDto customerDto = dto.getCustomerDetails();
			String customerId = dto.getCustomerDetails().getCustomerID();
			System.out.println("Getting Customer Id from dto customers " + customerId);
			Optional<CustomerMaster> optionalCustomer = customerRepo.findById(customerId);
			if (optionalCustomer.isPresent()) {
				CustomerMaster customer1 = optionalCustomer.get();
				System.out.println("Getting Customer Id " + customerId);
				entity.setCustomer(customer1);
			} else {
				throw new RuntimeException("Customer not found with ID: " + customerId);
			}
		}
		System.out.println("Getting customer Office ID" + dto.getCustomerOfficeId());

		System.out.println("PO Number: " + entity.getPoNumber());
		System.out
				.println("Customer: " + (entity.getCustomer() != null ? entity.getCustomer().getCustomerID() : "NULL"));
		System.out.println("Customer Office: "
				+ (entity.getCustomerOfficeId() != null ? entity.getCustomerOfficeId().getCustomerOfficeId() : "NULL"));
		if (dto.getCustomerOfficeId() != null) {
			CustomerOfficeMaster coM = customerOfficeMasterRepository.findById(dto.getCustomerOfficeId()).orElse(null);
			if (coM != null) {

				entity.setCustomerOfficeId(coM);
			}

		} else {
			entity.setCustomerOfficeId(null);
		}

		if (dto.getNodalId() != null) {
			NodalAgency nodalAgenc = nodalAgencyRepository.findById(dto.getNodalId()).orElse(null);
			if (nodalAgenc != null) {

				entity.setNodalId(nodalAgenc);
			}

		} else {
			entity.setNodalId(null);
		}
		entity.setConsigneePdfPath(dto.getConsigneePdfPath());
		entity.setSingleMultiple(dto.getSingleMultiple());

//		saving for customer in po_order ends here
		if (dto.getAmcDetails() != null) {

			AtomicInteger sno = new AtomicInteger(1);
//			dto.getAmcDetails().forEach(p -> {
//			
//				System.out.println("Description " + p.getDescription());
//				System.out.println("Quantitu " + p.getQuantity());
//			});
//			 String lastId = purchaseOrderAmcRepository.findLastPoAmcItemId();
//			    int startId  = (lastId != null) ? Integer.parseInt(lastId.substring(2)) + 1 : 1;

			int startId = 1;

			AtomicInteger nextId = new AtomicInteger(startId);

//			    Ashok Changes
			int startIdnew = 1;
			AtomicInteger newNextId = new AtomicInteger(startIdnew);

			List<PoItemAmc> amcProductList = dto.getAmcDetails().stream().map(p -> {
				PoItemAmc detail = new PoItemAmc();

//				
//				 Ashok Changes
//				 String newPOAmcItemId = dto.getPoNumber() + nextId.getAndIncrement();
				String newPOAmcItemId = dto.getPoNumber() + newNextId.getAndIncrement();

//		         String newPOAmcItemId = "SR" + nextId.getAndIncrement();

				System.out.println("PO_ITEM_AMC ID:" + newPOAmcItemId);
				detail.setSno(sno.getAndIncrement());
				detail.setDescription(p.getDescriptionBlock());
				detail.setQuantity(p.getQuantity());
				detail.setUnitPrice(p.getCostPerEquipment());
				detail.setPoItemId(newPOAmcItemId);
				detail.setPurchaseOrder(entity); // link back to parent
				return detail;
			}).toList();
			entity.setAmcDetails(amcProductList);
		}

		if (dto.getProductDetails() != null) {

			AtomicInteger sno = new AtomicInteger(1);
//			dto.getProductDetails().forEach(p -> {
//				System.out.println("Product Name: " + p.getDescription());
//				System.out.println("-----");
//			});
//			String lastId = purchaseOrderItemRepository.findLastPoItemId();
//			 int startId = (lastId != null) ? Integer.parseInt(lastId.substring(2)) + 1 : 1;
			int startId = 1;

			AtomicInteger nextId = new AtomicInteger(startId);
//			  AtomicInteger nextId = new AtomicInteger(startId);

			List<PoItem> productList = dto.getProductDetails().stream().map(p -> {
				PoItem detail = new PoItem();

//	            String newPOItemId = "PI" + nextId.getAndIncrement();
				String newPOItemId = dto.getPoNumber() + nextId.getAndIncrement();
				System.out.println("newPOItemId" + newPOItemId);
				detail.setPoItemId(newPOItemId);
//				poItemId

				detail.setSno(sno.getAndIncrement());

				detail.setQuantity(p.getQuantity());
				System.out.println("p.getQuantity()" + p.getQuantity());

				detail.setUnitPrice(p.getUnitPrice());
				System.out.println("p.getUnitPrice()" + p.getUnitPrice());

				detail.setTotalPrice(p.getTotalPrice());
				System.out.println("p.getTotalPrice()" + p.getTotalPrice());

				detail.setDescription(p.getDescription());
				System.out.println("p.getDescription()" + p.getDescription());
				detail.setUnit(p.getUnit());
				System.out.println("p.getUnit()" + p.getUnit());

//				shubham new code 
//				int tot_item=Integer.parseInt(p.getQuantity());
				detail.setAnalyseItem(0);
				detail.setGenItem(0);
				detail.setAnalyseItemCheck("Pending");
				detail.setGenItemCheck("Pending");
//				shubham new code ends here
//				System.out.println("enitity "+entity);
				detail.setPurchaseOrder(entity); // link back to parent
				return detail;

			}).toList();

			entity.setProductDetails(productList);
		}
		// PO CONSIGNEE SAVE Start
		// ⭐ SAVE JOB WORK DETAILS (Only when frontend sent + PO type is Project)
		if (poType.equalsIgnoreCase("Project") && dto.getJobWorkDetails() != null
				&& !dto.getJobWorkDetails().isEmpty()) {

			AtomicInteger sno = new AtomicInteger(1);

			// Fetch last PJ ID
			String lastId = poJobWorkRepository.findLastPoJobWorkId();
			int startId = (lastId != null) ? Integer.parseInt(lastId.substring(2)) + 1 : 1;
			AtomicInteger nextId = new AtomicInteger(startId);

			List<PoJobWork> jobWorkList = dto.getJobWorkDetails().stream().map(j -> {
				PoJobWork detail = new PoJobWork();

				String newPJId = "PJ" + nextId.getAndIncrement();
				detail.setPoJobWorkId(newPJId);

				detail.setSno(sno.getAndIncrement());
				detail.setDescription(j.getDescription());

				// 🟢 Correct date mapping
				detail.setTentativeDate(j.getTentativeDate());

				detail.setPurchaseOrder(entity);
				return detail;
			}).toList();

			entity.setJobWorkDetails(jobWorkList);
		}

		// end

		repo.save(entity);

		return new ApiResponsePO(true, "Purchase Order saved");
	}

//public ApiResponsePO savePurchaseOrderCombined(PurchaseOrderCombinedDTO dto) throws Exception {
//	
//	System.out.println("Save PruchaseOrder coming inside");
//		MergePurchaseOrder entity = new MergePurchaseOrder();
//		entity.setPoNumber(dto.getPoNumber());
//
//		if (dto.getItemsAmc() != null) {
//   
//			List<MergePoItemAmc> amcProductList = dto.getItemsAmc().stream().map(p -> {
//				MergePoItemAmc detail = new MergePoItemAmc();
//			
//				detail.setSno(p.getSno());
//				detail.setCombinedSno(p.getCombinedSno());
//				detail.setDescription(p.getDescription());
//				detail.setQuantity(p.getQuantity());
//				detail.setUnitPrice(p.getUnitPrice());
//				detail.setPoItemId(p.getPoItemId());
//				detail.setCombinedPoItemId(p.getCombinedPoItemId());
//				
//				detail.setMergePurchaseOrder(entity); // link back to parent
//				return detail;
//   				}).toList();
//			entity.setMergeAmcDetails(amcProductList);
//		}
//
//		if (dto.getItems()!= null) {
//			List<MergePoItem> productList = dto.getItems().stream().map(p -> {
//				MergePoItem detail = new MergePoItem();
//				
//				detail.setSno(p.getSno());
//				detail.setCombinedSno(p.getCombinedSno());
//				
//				detail.setQuantity(p.getQuantity());
//				
//				detail.setUnitPrice(p.getUnitPrice());
//				
//				detail.setTotalPrice(p.getTotalPrice());
//				
//				detail.setDescription(p.getDescription());
//				
//				detail.setUnit(p.getUnit());
//				
//				detail.setPoItemId(p.getPoItemId());
//				detail.setCombinedPoItemId(p.getCombinedPoItemId());
//				detail.setMergePurchaseOrder(entity); // link back to parent
//				return detail;
//
//			}).toList();
//		
//			
//			entity.setMergeProductDetails(productList);
//		}
//		
//		mergePurchaseOrderRepository.save(entity);
//		
//		 return new ApiResponsePO(true, "Purchase Order saved");
//	}

	@Transactional
	public ApiResponsePO savePurchaseOrderCombined(PurchaseOrderCombinedDTO dto) throws Exception {
		System.out.println("✅ Save Purchase Order Combined - Entered");

		// Create or reuse parent PO
		MergePurchaseOrder entity = new MergePurchaseOrder();
		entity.setPoNumber(dto.getPoNumber());

		// 🟣 Save AMC items (if present)
		if (dto.getItemsAmc() != null && !dto.getItemsAmc().isEmpty()) {
			List<MergePoItemAmc> amcItems = dto.getItemsAmc().stream().map(amc -> {
				MergePoItemAmc detail = new MergePoItemAmc();

				// ID auto-generated (no need to set)
				detail.setPoItemId(amc.getPoItemId());
			///	detail.setCombinedPoItemId(amc.getCombinedPoItemId());
				detail.setSno(amc.getSno());
			///	detail.setCombinedSno(amc.getCombinedSno());
				
				if(amc.getCombinedPoItemId() != null) {
				detail.setCombinedPoItemId(amc.getCombinedPoItemId());
				detail.setCombinedSno(amc.getCombinedSno());
				}
				else {
					detail.setCombinedPoItemId(amc.getPoItemId());
					detail.setCombinedSno(String.valueOf(amc.getSno()));
				}
				detail.setDescription(amc.getDescription());
				detail.setQuantity(amc.getQuantity());
				detail.setUnitPrice(amc.getUnitPrice());

				// link parent
				detail.setMergePurchaseOrder(entity);
				return detail;
			}).toList();

			entity.setMergeAmcDetails(amcItems);
		}

		// 🔵 Save Product items (if present)
		if (dto.getItems() != null && !dto.getItems().isEmpty()) {
			List<MergePoItem> productItems = dto.getItems().stream().map(item -> {
				MergePoItem detail = new MergePoItem();

				// ID auto-generated (skip manually setting ID)
				detail.setPoItemId(item.getPoItemId());
				
				detail.setSno(item.getSno());
				System.out.println(item);
				if(item.getCombinedPoItemId() != null) {
				detail.setCombinedPoItemId(item.getCombinedPoItemId());
				detail.setCombinedSno(item.getCombinedSno());
				}
				else {
					detail.setCombinedPoItemId(item.getPoItemId());
					detail.setCombinedSno(String.valueOf(item.getSno()));
				}

				detail.setUnitPrice(item.getUnitPrice());
				detail.setQuantity(item.getQuantity());
				detail.setTotalPrice(item.getTotalPrice());
				detail.setDescription(item.getDescription());

				detail.setMergePurchaseOrder(entity);
				return detail;
			}).toList();

			entity.setMergeProductDetails(productItems);
		}

		mergePurchaseOrderRepository.save(entity);

		return new ApiResponsePO(true, "✅ Purchase Order (Combined) saved successfully");
	}

//	@Transactional
//public ApiResponsePO updatePurchaseOrder(PurchaseOrderDto dto, String poType) throws Exception {
//		
//		
//		try {
//			// 1. Load existing entity
//		    PurchaseOrder entity = repo.findByPoNumber(dto.getPoNumber())
//		        .orElseThrow(() -> new RuntimeException("PO Number not found"));
//
//		   
////		    if (!entity.getBidNo().equals(dto.getBidNo()) && repo.existsByBidNo(dto.getBidNo())) {
////		        throw new DuplicateFieldException("Bid No already exists");
////		    }
////		    if (dto.getBidNo() != null && !dto.getBidNo().trim().isEmpty()) {
////	            if (repo.existsByBidNo(dto.getBidNo())) {
////	                throw new DuplicateFieldException("Bid No already exists");
////	            }
////	        }
////		    if (!entity.getRfpNo().equals(dto.getRfpNo()) && repo.existsByRfpNo(dto.getRfpNo())) {
////		        throw new DuplicateFieldException("RFP No already exists");
////		    }
//		    System.out.println("entered in update service");
//		    // 3. Update all fields
//		    entity.setPoDate(dto.getPoDate());
//		    entity.setRfpNo(dto.getRfpNo());
//		    entity.setRfpDate(dto.getRfpDate());
//		    entity.setRfpUploadPath(dto.getRfpFileUploadPath());
//		    
//		    entity.setBidNo(dto.getBidNo());
//		    entity.setBidDate(dto.getBidDate());
//		    entity.setBidUploadPath(dto.getBidFileUploadPath());
//		    System.out.println("poType"+poType);
//		    entity.setPoType(poType);
//		    entity.setAllowChanges("no");
//		    
//		    entity.setStartDate(dto.getStartDate());
//		    entity.setEndDate(dto.getEndDate());
//		    
//		    entity.setServiceStartDate(dto.getServiceStartDate());
//		    entity.setServiceEndDate(dto.getServiceEndDate());
//		    
//		    
//		    entity.setPoUploadPath(dto.getPoFileUploadPath());
//		    entity.setTotal(dto.getTotal());
//
//		    System.out.println(dto.getCustomer().getCustomerID());
//		    System.out.println(dto.getCustomerDetails().getCustomerID());
////		    CustomerMaster c1 = customerRepo.findById(dto.getCustomer().getCustomerID());
////		    CustomerMaster c1 = customerRepo.findById(dto.getCustomer().getCustomerID())
//		    		CustomerMaster c1 = customerRepo.findById(dto.getCustomerDetails().getCustomerID())
//		            .orElseThrow(() -> new RuntimeException("Customer not found"));
//		    entity.setCustomer(c1);
//		    
//		    if(dto.getCustomerOfficeId()!=null)
//			{
//				CustomerOfficeMaster coM = customerOfficeMasterRepository.findById(dto.getCustomerOfficeId()).orElse(null);
//	            if (coM!= null) {
//	               
//	            entity.setCustomerOfficeId(coM);
//	            }
//	            else {
//					entity.setCustomerOfficeId(null);
//				}
//
//			}
//		    
//		    
//
//			if(dto.getCustomerOfficeId()!=null)
//			{
//				CustomerOfficeMaster coM = customerOfficeMasterRepository.findById(dto.getCustomerOfficeId()).orElse(null);
//	            if (coM != null) {
//	              
//	            entity.setCustomerOfficeId(coM);
//	            }
//	           
//
//			}
//			 else {
//					entity.setCustomerOfficeId(null);
//				}
//			
//			if(dto.getNodalId()!=null)
//			{
//				NodalAgency nodalAgenc = nodalAgencyRepository.findById(dto.getNodalId()).orElse(null);
//	            if (nodalAgenc != null) {
//	            	
//	            entity.setNodalId(nodalAgenc);
//	            }
//	           
//
//			}
//			 else {
//					entity.setNodalId(null);
//				}
//			
//		    if(dto.getNodalId()!=null)
//			{
//				NodalAgency nodalAgenc = null;
////	            if (nodalAgenc.getNodalId() != null) {
////	            	nodalAgenc = nodalAgencyRepository.findById(dto.getNodalId()).orElse(null);
////	            entity.setNodalId(nodalAgenc);
////	            }
////	            else {
////					entity.setNodalId(null);
////				}
//				entity.setNodalId(null);
//
//			}
//			entity.setConsigneePdfPath(dto.getConsigneePdfPath());
//			entity.setSingleMultiple(dto.getSingleMultiple());
//	
////		  new 
//		  if (dto.getProductDetails() != null) {
//			  try {
////		            entity.getProductDetails().clear();
//		            purchaseOrderItemRepository.deleteAll(entity.getProductDetails());
//		            purchaseOrderItemRepository.flush(); 
//		            entity.getProductDetails().clear();
//		        } catch (Exception e) {
//		            System.out.println("❌ Error clearing productDetails: " + e.getMessage());
//		            e.printStackTrace();
//		            entity.setProductDetails(new ArrayList<>()); // reset if clear fails
//		        }
//			  
//			    String lastId = purchaseOrderItemRepository.findLastPoItemId();
//			    int startId = (lastId != null) ? Integer.parseInt(lastId.substring(2)) + 1 : 1;
//			    AtomicInteger nextId = new AtomicInteger(startId);
//			    AtomicInteger sno = new AtomicInteger(1);
//
//			    List<PoItem> productList = dto.getProductDetails().stream().map(p -> {
//			        PoItem detail = new PoItem();
//			        detail.setPoItemId("PI" + nextId.getAndIncrement());
//			        detail.setSno(sno.getAndIncrement());
//			        detail.setDescription(p.getDescription());
//			        detail.setQuantity(p.getQuantity());
//			        detail.setUnitPrice(p.getUnitPrice());
//			        detail.setTotalPrice(p.getTotalPrice());
//			        detail.setUnit(p.getUnit());
//			        detail.setAnalyseItem(0);
//			        detail.setGenItem(0);
//			        detail.setAnalyseItemCheck("Pending");
//			        detail.setGenItemCheck("Pending");
//			        detail.setPurchaseOrder(entity);
//			        return detail;
//			    }).toList();
//			    
//			    entity.getProductDetails().addAll(productList);
//    
//			}
////		  new ends
//	
//		  
//		  if (dto.getAmcDetails() != null) {
//			  
//			  try {
//			        purchaseOrderAmcRepository.deleteAll(entity.getAmcDetails());
//			        purchaseOrderAmcRepository.flush();
//			        entity.getAmcDetails().clear();
//			    } catch (Exception e) {
//			        e.printStackTrace();
//			        entity.setAmcDetails(new ArrayList<>());
//			    }
////			    String lastId = purchaseOrderAmcRepository.findLastPoAmcItemId();
////			    int startId = (lastId != null) ? Integer.parseInt(lastId.substring(2)) + 1 : 1;
////			    AtomicInteger nextId = new AtomicInteger(startId);
//			    AtomicInteger sno = new AtomicInteger(1);
//
////			    Ashok Changes
//				int startIdnew=1;
//				 AtomicInteger newNextId = new AtomicInteger(startIdnew);
//		     
//			    
//			    
//			    List<PoItemAmc> amcList = dto.getAmcDetails().stream().map(p -> {
//			        PoItemAmc amc = new PoItemAmc();
////			        String newPOAmcItemId = dto.getPoNumber() + newNextId.getAndIncrement();
////			        amc.setPoItemId("SR" + nextId.getAndIncrement());
//			        amc.setPoItemId(dto.getPoNumber() + newNextId.getAndIncrement());
//			        
//			        
//			        
//			        
//			        amc.setSno(sno.getAndIncrement());
//			        amc.setDescription(p.getDescriptionBlock());
//			        amc.setQuantity(p.getQuantity());
//			        amc.setUnitPrice(p.getCostPerEquipment());
//			        amc.setPurchaseOrder(entity);
//			        return amc;
//			    }).toList();
//
//			    if (entity.getAmcDetails() != null) {
//			        entity.getAmcDetails().clear();
//			        entity.getAmcDetails().addAll(amcList);
//			    } else {
//			        entity.setAmcDetails(amcList);
//			    }
//			}
//
//		  
////		  if (dto.getPoConsignee() != null) {
////			    String lastId = purchaseOrderConsigneeRepository.findLastConsigneeId();
////			    int nextId = (lastId != null) ? Integer.parseInt(lastId.substring(2)) + 1 : 1;
////			    String newPOConsigneeId = "CS" + nextId;
////
////			    PoConsignee poConsigneeDetails = new PoConsignee();
////			    poConsigneeDetails.setConsigneeId(newPOConsigneeId);
////			    poConsigneeDetails.setConsigneeName(dto.getPoConsignee().getConsigneeName());
////			    poConsigneeDetails.setAddress1(dto.getPoConsignee().getAddress1());
////			    poConsigneeDetails.setAddress2(dto.getPoConsignee().getAddress2());
////			    poConsigneeDetails.setState(dto.getPoConsignee().getState());
////			    poConsigneeDetails.setDistrict(dto.getPoConsignee().getDistrict());
////			    poConsigneeDetails.setEmail(dto.getPoConsignee().getEmail());
////			    poConsigneeDetails.setContact(dto.getPoConsignee().getContact());
////			    poConsigneeDetails.setPincode(dto.getPoConsignee().getPincode());
////			    poConsigneeDetails.setConsigneePdfPath(dto.getPoConsignee().getConsigneePdfPath());
////			    poConsigneeDetails.setSingleMultiple(dto.getPoConsignee().getSingleMultiple());
////			    poConsigneeDetails.setPurchaseOrder(entity);
////
////			    
////			    if (entity.getPoConsignee() != null) {
////			        // just update fields, DO NOT reset consigneeId
////			        PoConsignee existing = entity.getPoConsignee();
////			        existing.setConsigneeName(dto.getPoConsignee().getConsigneeName());
////			        existing.setAddress1(dto.getPoConsignee().getAddress1());
////			        existing.setAddress2(dto.getPoConsignee().getAddress2());
////			        existing.setState(dto.getPoConsignee().getState());
////			        existing.setDistrict(dto.getPoConsignee().getDistrict());
////			        existing.setEmail(dto.getPoConsignee().getEmail());
////			        existing.setContact(dto.getPoConsignee().getContact());
////			        existing.setPincode(dto.getPoConsignee().getPincode());
////			        existing.setConsigneePdfPath(dto.getPoConsignee().getConsigneePdfPath());
////			        existing.setSingleMultiple(dto.getPoConsignee().getSingleMultiple());
////			    } 
////			}
//
//		  System.out.println("ProductDetails IDs: " + entity.getProductDetails().stream().map(PoItem::getPoItemId).toList());
//		  System.out.println("AMC IDs: " + entity.getAmcDetails().stream().map(PoItemAmc::getPoItemId).toList());
////		  System.out.println("Consignee ID: " + (entity.getPoConsignee() != null ? entity.getPoConsignee().getConsigneeId() : "null"));
//		  
//		  repo.save(entity);
//
//		  return new ApiResponsePO(true, "Purchase Order updated successfully");
//		} catch (Exception e) {
//			  System.out.println("❌ Exception in updatePurchaseOrder: " + e.getMessage());
//		        e.printStackTrace();
//		        throw e; 
//		}
//
//}

//	@Transactional
	public ApiResponsePO updatePurchaseOrder(PurchaseOrderDto dto, String poType) throws Exception {

		try {
			// 1. Load existing entity
			PurchaseOrder entity = repo.findByPoNumber(dto.getPoNumber())
					.orElseThrow(() -> new RuntimeException("PO Number not found"));
			System.out.println("entered in update service");
			// 3. Update all fields
			entity.setPoDate(dto.getPoDate());
			entity.setRfpNo(dto.getRfpNo());
			entity.setRfpDate(dto.getRfpDate());
			entity.setRfpUploadPath(dto.getRfpFileUploadPath());

			entity.setBidNo(dto.getBidNo());
			entity.setBidDate(dto.getBidDate());
			entity.setBidUploadPath(dto.getBidFileUploadPath());
			System.out.println("poType" + poType);
			entity.setPoType(poType);
			entity.setAllowChanges("no");

			entity.setStartDate(dto.getStartDate());
			entity.setEndDate(dto.getEndDate());

			entity.setServiceStartDate(dto.getServiceStartDate());
			entity.setServiceEndDate(dto.getServiceEndDate());

			entity.setPoUploadPath(dto.getPoFileUploadPath());
			entity.setTotal(dto.getTotal());

			System.out.println(dto.getCustomer().getCustomerID());
			System.out.println(dto.getCustomerDetails().getCustomerID());
			CustomerMaster c1 = customerRepo.findById(dto.getCustomerDetails().getCustomerID())
					.orElseThrow(() -> new RuntimeException("Customer not found"));
			entity.setCustomer(c1);

			if (dto.getCustomerOfficeId() != null) {
				CustomerOfficeMaster coM = customerOfficeMasterRepository.findById(dto.getCustomerOfficeId())
						.orElse(null);
				if (coM != null) {
					entity.setCustomerOfficeId(coM);
				} else {
					entity.setCustomerOfficeId(null);
				}

			}

			if (dto.getCustomerOfficeId() != null) {
				CustomerOfficeMaster coM = customerOfficeMasterRepository.findById(dto.getCustomerOfficeId())
						.orElse(null);
				if (coM != null) {

					entity.setCustomerOfficeId(coM);
				}

			} else {
				entity.setCustomerOfficeId(null);
			}

			if (dto.getNodalId() != null) {
				NodalAgency nodalAgenc = nodalAgencyRepository.findById(dto.getNodalId()).orElse(null);
				if (nodalAgenc != null) {

					entity.setNodalId(nodalAgenc);
				}

			} else {
				entity.setNodalId(null);
			}

			if (dto.getNodalId() != null) {
				NodalAgency nodalAgenc = null;
//		          
				entity.setNodalId(null);

			}
			entity.setConsigneePdfPath(dto.getConsigneePdfPath());
			entity.setSingleMultiple(dto.getSingleMultiple());

			if (dto.getProductDetails() != null) {
				try {
					// 1️⃣ Existing items in DB
					List<PoItem> existingItems = new ArrayList<>(entity.getProductDetails());
					Map<String, PoItem> existingMap = existingItems.stream().filter(p -> p.getPoItemId() != null)
							.collect(Collectors.toMap(PoItem::getPoItemId, p -> p));

					// 2️⃣ DTO items
					List<PoItem> updatedItems = new ArrayList<>();

					// 3️⃣ Prepare next ID and S.No.
					String lastId = purchaseOrderItemRepository.findLastPoItemId();
					int startId = (lastId != null) ? Integer.parseInt(lastId.substring(2)) + 1 : 1;
					AtomicInteger nextId = new AtomicInteger(startId);

					int maxSno = existingItems.stream()
//				                .mapToInt(p -> p.getSno() != null ? p.getSno() : 0)
							.mapToInt(p -> p.getSno() != ' ' ? p.getSno() : 0).max().orElse(0);
					AtomicInteger snoCounter = new AtomicInteger(maxSno + 1);

					// 4️⃣ Update existing or add new
					for (ItemDetailDto p : dto.getProductDetails()) {
						if (p.getPoItemId() != null && existingMap.containsKey(p.getPoItemId())) {
							// Existing -> update all fields
							PoItem existing = existingMap.get(p.getPoItemId());
							existing.setDescription(p.getDescription());
							existing.setQuantity(p.getQuantity());
							existing.setUnitPrice(p.getUnitPrice());
							existing.setTotalPrice(p.getTotalPrice());
							existing.setUnit(p.getUnit());
//				                existing.setAnalyseItemCheck(
//				                        p.getAnalyseItemCheck() != null ? p.getAnalyseItemCheck() : existing.getAnalyseItemCheck());
//				                existing.setGenItemCheck(
//				                        p.getGenItemCheck() != null ? p.getGenItemCheck() : existing.getGenItemCheck());
							updatedItems.add(existing);
						} else {
							// New -> insert new row
							PoItem newItem = new PoItem();
							newItem.setPoItemId("PI" + nextId.getAndIncrement());
							newItem.setSno(snoCounter.getAndIncrement());
							newItem.setDescription(p.getDescription());
							newItem.setQuantity(p.getQuantity());
							newItem.setUnitPrice(p.getUnitPrice());
							newItem.setTotalPrice(p.getTotalPrice());
							newItem.setUnit(p.getUnit());
							newItem.setAnalyseItem(0);
							newItem.setGenItem(0);
							newItem.setAnalyseItemCheck("Pending");
							newItem.setGenItemCheck("Pending");
							newItem.setPurchaseOrder(entity);
							updatedItems.add(newItem);
						}
					}

					// 5️⃣ Delete missing ones
					Set<String> dtoIds = dto.getProductDetails().stream().map(ItemDetailDto::getPoItemId)
							.filter(Objects::nonNull).collect(Collectors.toSet());

					List<PoItem> toDelete = existingItems.stream()
							.filter(p -> p.getPoItemId() != null && !dtoIds.contains(p.getPoItemId()))
							.collect(Collectors.toList());

					if (!toDelete.isEmpty()) {
						purchaseOrderItemRepository.deleteAll(toDelete);
					}

					// 6️⃣ Final update
					entity.getProductDetails().clear();
					entity.getProductDetails().addAll(updatedItems);

				} catch (Exception e) {
					System.err.println("❌ Error updating productDetails: " + e.getMessage());
					e.printStackTrace();
				}
			}
//			  new ends

			if (dto.getAmcDetails() != null) {

				try {
					purchaseOrderAmcRepository.deleteAll(entity.getAmcDetails());
					purchaseOrderAmcRepository.flush();
					entity.getAmcDetails().clear();
				} catch (Exception e) {
					e.printStackTrace();
					entity.setAmcDetails(new ArrayList<>());
				}
//				    String lastId = purchaseOrderAmcRepository.findLastPoAmcItemId();
//				    int startId = (lastId != null) ? Integer.parseInt(lastId.substring(2)) + 1 : 1;
//				    AtomicInteger nextId = new AtomicInteger(startId);
				AtomicInteger sno = new AtomicInteger(1);

//				    Ashok Changes
				int startIdnew = 1;
				AtomicInteger newNextId = new AtomicInteger(startIdnew);

				List<PoItemAmc> amcList = dto.getAmcDetails().stream().map(p -> {
					PoItemAmc amc = new PoItemAmc();
//				        String newPOAmcItemId = dto.getPoNumber() + newNextId.getAndIncrement();
//				        amc.setPoItemId("SR" + nextId.getAndIncrement());
					amc.setPoItemId(dto.getPoNumber() + newNextId.getAndIncrement());

					amc.setSno(sno.getAndIncrement());
					amc.setDescription(p.getDescriptionBlock());
					amc.setQuantity(p.getQuantity());
					amc.setUnitPrice(p.getCostPerEquipment());
					amc.setPurchaseOrder(entity);
					return amc;
				}).toList();

				if (entity.getAmcDetails() != null) {
					entity.getAmcDetails().clear();
					entity.getAmcDetails().addAll(amcList);
				} else {
					entity.setAmcDetails(amcList);
				}
			}

			System.out.println(
					"ProductDetails IDs: " + entity.getProductDetails().stream().map(PoItem::getPoItemId).toList());
			System.out.println("AMC IDs: " + entity.getAmcDetails().stream().map(PoItemAmc::getPoItemId).toList());
//			  System.out.println("Consignee ID: " + (entity.getPoConsignee() != null ? entity.getPoConsignee().getConsigneeId() : "null"));

			repo.save(entity);

			return new ApiResponsePO(true, "Purchase Order updated successfully");
		}
//			catch (Exception e) {
//				  System.out.println("❌ Exception in updatePurchaseOrder: " + e.getMessage());
//			        e.printStackTrace();
//			        throw e; 
//			}
		catch (DataIntegrityViolationException dive) {
			// ✅ Catch FK violation here before transaction rollback
			String message = dive.getRootCause() != null ? dive.getRootCause().getMessage() : dive.getMessage();

			if (message != null && (message.contains("violates foreign key constraint")) || message
					.contains("Transaction silently rolled back because it has been marked as rollback-only")) {
				throw new RuntimeException("Cannot delete PO item,it's linked with Analysed Data.");
			} else {
				throw new RuntimeException("Database integrity error: " + message);
			}

		} catch (Exception e) {
			// Other unexpected exceptions
			e.printStackTrace();
			throw new RuntimeException("Unexpected error while updating Purchase Order: " + e.getMessage());
		}

	}

//    return new ApiResponsePO(true, "Purchase Order updated successfully");
//	}

	public List<String> getAllPoNumbers() {
		return repo.findAllPoNumbers(); // Custom repository method
	}

	public List<PoNumberWithTypeQuery> getAllPoNumbersWithType() {
		return repo.findAllPoNumbersWithType(); // Custom repository method
	}

	public List<String> getPoNumbersProduct() {
		return repo.findPoNumbersProduct(); // Custom repository method
	}

	public List<String> getPoNumbersProductAnalysed() {
		return repo.findPoNumbersProductAnalysed(); // Custom repository method
	}

	public List<String> getPoNumbersAmc() {
		return repo.findPoNumbersAmc(); // Custom repository method
	}

	public PurchaseOrderDto getByPoNumber(String poNumber) {
		PurchaseOrder entity = repo.findByPoNumber(poNumber).orElseThrow(() -> new RuntimeException("PO not found"));

		return convertToDto(entity);
	}

	public PurchaseOrderAllDto getByPoNumberNewdto(String poNumber) {
		PurchaseOrder entity = repo.findByPoNumber(poNumber).orElseThrow(() -> new RuntimeException("PO not found"));

		return convertToDtoNew(entity);
	}

	private PurchaseOrderAllDto convertToDtoNew(PurchaseOrder entity) {
		ModelMapper modelMapper = new ModelMapper();
//		return modelMapper.map(entity, PurchaseOrderAllDto.class);
		// ✅ map PurchaseOrder to DTO
		PurchaseOrderAllDto dto = modelMapper.map(entity, PurchaseOrderAllDto.class);
		// ✅ add customer mapping
		if (entity.getCustomer() != null) {
			CustomerMasterDto customerDto = modelMapper.map(entity.getCustomer(), CustomerMasterDto.class);
			dto.setCustomer(customerDto);
		}

		if (entity.getCustomerOfficeId() != null) {
			CustomerOfficeMasterDto customerOfficeDto = modelMapper.map(entity.getCustomerOfficeId(),
					CustomerOfficeMasterDto.class);
			dto.setCustomerOfficeDetails(customerOfficeDto);
		}

		// ✅ custom rename (if ModelMapper doesn't handle @JsonProperty)
		dto.setPoFileUploadPath(entity.getPoUploadPath());
		dto.setBidFileUploadPath(entity.getBidUploadPath());
		dto.setRfpFileUploadPath(entity.getRfpUploadPath());
//	    dto.setAmcDetails(entity.getAmcDetails());

		List<ItemDetailAmcDto> amcDtos = entity.getAmcDetails().stream().map(amc -> {
			ItemDetailAmcDto amcDto = new ItemDetailAmcDto();
//	                amcDto.setAmcItemId(amc.getPoItemId());
			amcDto.setPoItemId(amc.getPoItemId());
			amcDto.setSno(amc.getSno());
			amcDto.setDescriptionBlock(amc.getDescription()); // custom rename
			amcDto.setQuantity(amc.getQuantity());
			amcDto.setCostPerEquipment(amc.getUnitPrice()); // custom rename
			return amcDto;
		}).collect(Collectors.toList());

		dto.setAmcDetails(amcDtos);

		// If you want explicit collections mapping, you can still add:
		// dto.setProductDetails(entity.getProductDetails()
		// .stream().map(item -> modelMapper.map(item, ItemDetailDto.class))
		// .collect(Collectors.toList()));

		return dto;
	}

	private PurchaseOrderDto convertToDto(PurchaseOrder entity) {
		ModelMapper modelMapper = new ModelMapper();
		return modelMapper.map(entity, PurchaseOrderDto.class);
//		
//		 PurchaseOrderDto dto = modelMapper.map(entity, PurchaseOrderDto.class);
//
//		    dto.setProductDetails(entity.getProductDetails()
//		        .stream()
//		        .map(item -> modelMapper.map(item, ItemDetailDto.class))
//		        .collect(Collectors.toList()));

//		    dto.setConsigneeDetails(entity.getConsigneeDetails()
//		        .stream()
//		        .map(item -> modelMapper.map(item, ItemDetailConsigneeDto.class))
//		        .collect(Collectors.toList()));

		// same for amcDetails, fmsDetails, consigneeAmcDetails...

//		    return dto;
	}

	private ItemDetailDto ItemconvertToDto(PoItem entity) {
		ModelMapper modelMapper = new ModelMapper();
		return modelMapper.map(entity, ItemDetailDto.class);
	}

//	public PurchaseOrderDto getByOrganisationMinistry(String organisationMinistry) {
//		PurchaseOrder entity = repo.findByOrgMinistry(organisationMinistry)
//				.orElseThrow(() -> new RuntimeException("Organization Ministry not found"));
//		return convertToDto(entity);
//
//		// Here you can write your logic to fetch PurchaseOrderDto based on
//		// organisationMinistry
////        return repository.findByOrganisationMinistryContaining(organisationMinistry); // Adjust according to your repository's method
//	}

//    private PurchaseOrderDto convertToDto(PurchaseOrder entity) {
//        // Configure date mapping if needed
//        TypeMap<PurchaseOrder, PurchaseOrderDto> typeMap = modelMapper.getTypeMap(PurchaseOrder.class, PurchaseOrderDto.class);
//        if (typeMap == null) {
//            modelMapper.createTypeMap(PurchaseOrder.class, PurchaseOrderDto.class)
//                .addMapping(PurchaseOrder::getPoDate, PurchaseOrderDto::setPoDate);
//        }
//        
//        return modelMapper.map(entity, PurchaseOrderDto.class);
//    }

	private String toNullIfEmpty(String value) {
		return (value == null || value.trim().isEmpty()) ? null : value.trim();
	}

//	 26-08-2025 commented 12:50PM
//	public List<PurchaseOrderViewDto> searchByModel(String model) {
//		return purchaseOrderItemRepository.findByModelContaining(model);
//	}
//	 26-08-2025 commented 12:50PM
//	public List<PurchaseOrderViewDto> searchByBrand(String model) {
//		return purchaseOrderItemRepository.findByBrandContaining(model);
//	}

	public List<PurchaseOrderViewDto> searchByAllFields(String model, String brand, String productName, String poNumber,
			String fromDate, String toDate) {

		System.out.println("SERVICE FROM DATE" + fromDate);
		System.out.println("SERVICE TO DATE" + toDate);
		return purchaseOrderItemRepository.searchByAllFields(model, brand, productName, poNumber, fromDate, toDate);
	}

//	 26-08-2025 commented 12:50PM
//	public List<PoAnalysisFetchPoOrderDTO> searchByAllFieldsGem(String poNumber) {
	public List<PoAnalysisFetchPoOrderNewDto> searchByAllFieldsGem(String poNumber) {
		return purchaseOrderItemRepository.searchByAllFieldsGem(poNumber);
	}

//	[[[[[[[[[[[[[[nikhil new code dec 30]]]]]]]]]]]]]]
	public List<PoJobWorkDto> getJobWorkDetailsByPoNumber(String poNumber) {
	    return poJobWorkRepository.searchJobWork(poNumber);
	}

	
//	[[[[[[[[[[[[[[new code end]]]]]]]]]]]]]]
	public List<PoAnalysisFetchPoOrderNewDto> searchByAllFieldsGemCombine(String poNumber) {
		return purchaseOrderItemRepository.searchByAllFieldsGemCombine(poNumber);
	}

	public List<PoAnalysisUpdateFetchPoOrderNewDto> searchByAllFieldsGemUpdate(String poNumber) {
		return purchaseOrderItemRepository.searchByAllFieldsGemUpdate(poNumber);
	}

	public List<PoAnalysisFetchPoOrderDTO> searchByAllFieldsGemMerge(String poNumber) {
		return purchaseOrderItemRepository.searchByAllFieldsGemMerge(poNumber);
	}

//	26-08-2025 commented 12:50PM
//	public List<PurchaseOrderViewDtoSnoAmc> searchByAllFieldsGemAmc(String poNumber) {
	public List<PoAnalysisFetchPoOrderAMCDTO> searchByAllFieldsGemAmc(String poNumber) {

//		System.out.println("printinh all values gem amc");
//		System.out.println(purchaseOrderAmcRepository.searchByAllFieldsGemAmc(poNumber));
//		purchaseOrderAmcRepository.searchByAllFieldsGemAmc(poNumber).forEach(System.out::println);
		return purchaseOrderAmcRepository.searchByAllFieldsGemAmcNew(poNumber);
	}

//	 26-08-2025 commented 12:50PM
//	public List<PurchaseOrderViewDto> searchByAll(String model, String brand, String productName, String fromDate,
//			String toDate) {
//		List<PurchaseOrderViewDto> allOrders = purchaseOrderItemRepository.searchByAll(model, brand, productName,
//				fromDate, toDate);
//
//		// Date format from DB poDate (e.g. '25-Apr-2024')
//		DateTimeFormatter dbFormatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy", Locale.ENGLISH);
//		// Date format from frontend (e.g. '5/14/2025')
//		DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("M/d/yyyy");
//
//		// Parse input date range
//		LocalDate from = (fromDate != null && !fromDate.isEmpty()) ? LocalDate.parse(fromDate, inputFormatter) : null;
//		LocalDate to = (toDate != null && !toDate.isEmpty()) ? LocalDate.parse(toDate, inputFormatter) : null;
//
//		return allOrders.stream()
//				.filter(po -> description == null || model.isEmpty()
//						|| po.getModel().toLowerCase().contains(model.toLowerCase()))
//				.filter(po -> brand == null || brand.isEmpty()
//						|| po.getBrand().toLowerCase().contains(brand.toLowerCase()))
//				.filter(po -> productName == null || productName.isEmpty()
//						|| po.getProductName().toLowerCase().contains(productName.toLowerCase()))
//				.filter(po -> {
//					try {
//						LocalDate poDate = LocalDate.parse(po.getPoDate(), dbFormatter);
//						boolean afterFrom = from == null || !poDate.isBefore(from);
//						boolean beforeTo = to == null || !poDate.isAfter(to);
//						return afterFrom && beforeTo;
//					} catch (Exception e) {
//						return false;
//					}
//				}).collect(Collectors.toList());
//
////		  return purchaseOrderItemRepository.searchByAll(model,brand,productName,fromDate,toDate);
//	}
//	

	private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy", Locale.ENGLISH);

	public List<PurchaseOrder> finalSearchPurchaseOrders(String poNumber, String productName, String model,
			String brand, String description, String buyerAddress, String buyerContact, String fromDate,
			String toDate) {

		return repo.findAll((root, query, cb) -> {
			List<Predicate> predicates = new ArrayList<>();

			if (poNumber != null && !poNumber.isEmpty())
				predicates.add(cb.like(root.get("poNumber"), "%" + poNumber + "%"));

			if (buyerAddress != null && !buyerAddress.isEmpty())
				predicates.add(cb.like(root.get("buyerAddress"), "%" + buyerAddress + "%"));

			if (buyerContact != null && !buyerContact.isEmpty())
				predicates.add(cb.like(root.get("buyerContact"), "%" + buyerContact + "%"));

// Filtering based on date string comparison
			if (fromDate != null && !fromDate.isEmpty())
				predicates.add(cb.greaterThanOrEqualTo(root.get("poDate"), fromDate));

			if (toDate != null && !toDate.isEmpty())
				predicates.add(cb.lessThanOrEqualTo(root.get("poDate"), toDate));

			if (productName != null || brand != null || model != null) {
				Join<?, ?> itemJoin = root.join("productDetails", JoinType.LEFT);
				if (productName != null && !productName.isEmpty())
					predicates.add(cb.like(itemJoin.get("productName"), "%" + productName + "%"));
				if (brand != null && !brand.isEmpty())
					predicates.add(cb.like(itemJoin.get("brand"), "%" + brand + "%"));
				if (model != null && !model.isEmpty())
					predicates.add(cb.like(itemJoin.get("model"), "%" + model + "%"));
			}

			if (description != null && !description.isEmpty()) {
				Join<?, ?> amcJoin = root.join("amcDetails", JoinType.LEFT);
				predicates.add(cb.like(amcJoin.get("description"), "%" + description + "%"));
			}

			return cb.and(predicates.toArray(new Predicate[0]));

		});
	}

	public void deleteById(String id) {
		repo.deleteById(id);
	}

//public Optional<PurchaseOrder> getById(Long id) {
//return repo.findById(id);
//}

	public List<PurchaseOrderReportRow> getReportByFinancialYear(LocalDate startDate, LocalDate endDate) {
		return repo.findReportByPoDateFYBetween(startDate, endDate);
	}

	public List<PurchaseOrderReportRow> searchPurchaseOrdersBefore(String poNumber, String poType, LocalDate startDate,
			LocalDate endDate, String customerName, String customerDepartment, String itemDescription,
			String amcDescription) {

		return repo.searchPurchaseOrdersNewCustomerWithItems(poNumber, poType, startDate, endDate, customerName,
				customerDepartment, itemDescription, amcDescription);
	}

	public List<PurchaseOrderReportRow> searchPurchaseOrders(String poNumber, String poType, LocalDate startDate,
			LocalDate endDate, String customerName, String customerDepartment, String itemDescription,
			String amcDescription) {

		Specification<PurchaseOrder> spec = (root, query, cb) -> {
			// Make sure duplicates are avoided
			query.distinct(true);

			List<Predicate> predicates = new ArrayList<>();

			if (poNumber != null && !poNumber.isBlank()) {
				predicates.add(cb.like(cb.lower(root.get("poNumber")), "%" + poNumber.toLowerCase() + "%"));
			}
			if (poType != null && !poType.isBlank()) {
				predicates.add(cb.like(cb.lower(root.get("poType")), "%" + poType.toLowerCase() + "%"));
			}
			if (startDate != null) {
				predicates.add(cb.greaterThanOrEqualTo(root.get("poDate"), startDate));
			}
			if (endDate != null) {
				predicates.add(cb.lessThanOrEqualTo(root.get("poDate"), endDate));
			}

			if (customerName != null && !customerName.isBlank()) {
				Join<PurchaseOrder, CustomerMaster> customerJoin = root.join("customer", JoinType.INNER);
				predicates.add(
						cb.like(cb.lower(customerJoin.get("customerName")), "%" + customerName.toLowerCase() + "%"));
			}
			if (customerDepartment != null && !customerDepartment.isBlank()) {
				Join<PurchaseOrder, CustomerMaster> customerJoin = root.join("customer", JoinType.INNER);
				predicates.add(cb.like(cb.lower(customerJoin.get("customerDepartment")),
						"%" + customerDepartment.toLowerCase() + "%"));
			}

			if (itemDescription != null && !itemDescription.isBlank()) {
				Join<PurchaseOrder, PoItem> itemJoin = root.join("productDetails", JoinType.LEFT);
				predicates
						.add(cb.like(cb.lower(itemJoin.get("description")), "%" + itemDescription.toLowerCase() + "%"));
			}
			if (amcDescription != null && !amcDescription.isBlank()) {
				Join<PurchaseOrder, PoItemAmc> amcJoin = root.join("amcDetails", JoinType.LEFT);
				predicates.add(cb.like(cb.lower(amcJoin.get("description")), "%" + amcDescription.toLowerCase() + "%"));
			}

			return cb.and(predicates.toArray(new Predicate[0]));
		};

		List<PurchaseOrder> pos = repo.findAll(spec);

		// map to DTO
		return pos.stream()
				.map(po -> new PurchaseOrderReportRow(po.getPoNumber(), po.getPoDate(),
						po.getCustomer().getCustomerName(), po.getCustomer().getCustomerDepartment(),
						po.getCustomer().getCustomerType(), po.getPoType(), po.getRfpUploadPath(),
						po.getBidUploadPath(), po.getPoUploadPath()))
				.toList();
	}

}
