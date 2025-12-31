package com.super_admin_erp.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.super_admin_erp.dto.PoAnalysisRecevingDTO;
import com.super_admin_erp.dto.PoAnalysisUpdatingDTO;
import com.super_admin_erp.dto.ProductLineItemBifurcationDTO;
import com.super_admin_erp.model.AnalysisJobWork;
import com.super_admin_erp.model.AnalysisPo;
import com.super_admin_erp.model.AnalysisPoAmc;
import com.super_admin_erp.model.AnalysisPoProduct;
import com.super_admin_erp.model.CustomerMaster;
import com.super_admin_erp.model.MergePoItem;
import com.super_admin_erp.model.Oem;
import com.super_admin_erp.model.PoItem;
import com.super_admin_erp.model.PoItemAmc;
import com.super_admin_erp.model.PurchaseOrder;
import com.super_admin_erp.model.Vendor;
import com.super_admin_erp.repository.AnalysisJobWorkRepository;
import com.super_admin_erp.repository.AnalysisPoAmcRepository;
import com.super_admin_erp.repository.AnalysisPoProductRepository;
import com.super_admin_erp.repository.AnalysisPoRepository;
import com.super_admin_erp.repository.MergePoItemRepository;
import com.super_admin_erp.repository.OemRepository;
import com.super_admin_erp.repository.ProductItemLineBifurcationRepository;
import com.super_admin_erp.repository.PurchaseOrderAmcRepository;
import com.super_admin_erp.repository.PurchaseOrderItemRepository;
import com.super_admin_erp.repository.PurchaseOrderRepository;
import com.super_admin_erp.repository.VendorRepository;

import jakarta.transaction.Transactional;

@Service
public class ProductItemLineBifurcationService {

	private final ProductItemLineBifurcationRepository repository;

    public ProductItemLineBifurcationService(ProductItemLineBifurcationRepository repository) {
        this.repository = repository;
    }

   
//    shubham new code here
    @Autowired
    private PurchaseOrderRepository poRepository;
    
    @Autowired
    private PurchaseOrderItemRepository poItemRepository;
    
    @Autowired
    private PurchaseOrderAmcRepository poItemAmcRepository;
    
    @Autowired
    private ProductItemLineBifurcationRepository poLineBifurcationRepository;
    
    @Autowired
    private AnalysisPoRepository analysisPoRepository;
    
//    new codes 4-9-25
    public List<Map<String, Object>> getProductsByPoAndVendor(String poNumber, String vendorId) {
        return poLineBifurcationRepository.findProductsByPoAndVendor(poNumber, vendorId);
    }
    
    public List<Map<String, Object>> getAmcByPoAndVendor(String poNumber, String vendorId) {
        return poLineBifurcationRepository.findAmcByPoAndVendor(poNumber, vendorId);
    }
    public List<Map<String, Object>> getAllItemsByPoAndVendor(String poNumber, String vendorId) {
        return poLineBifurcationRepository.findProjectByPoAndVendor(poNumber, vendorId);
    }
//    new code 4-9-25 ends here
    
    
//    shubham new code ends here
    
//    public void saveAll(List<ProductLineItemBifurcationDTO> items) {
//        List<ProductItemLineBifurcation> entities = items.stream().map(dto -> {
//        	ProductItemLineBifurcation entity = new ProductItemLineBifurcation();
//           
//            
////            shubham new code
//            
//            PurchaseOrder po = poRepository.findByPoNumber(dto.getGemNo()).orElse(null);
//
//            if (po != null) {
//                po.getProductDetails()                               // list<PurchaseOrderItem>
//                  .stream()
//                  .filter(it -> it.getSno() == dto.getSno())         // match by serial number
//                  .findFirst()
//                  .ifPresent(it -> {
//                      // increment analyseItem
//                      int currentAnalyse = it.getAnalyseItem() == null ? 0 : it.getAnalyseItem();
////                      if(currentAnalyse==it.getTotItem())
////                      {
////                    	  it.setAnalyseItemCheck("Done");
////                    	 
////                      }else {
//                    	  
//                    	  entity.setGemNo(dto.getGemNo());
//                          entity.setSno(dto.getSno());
//                          entity.setDescription(dto.getDescription());
//                          entity.setPartNo(dto.getPartNo());
//                          entity.setModelNo(dto.getModelNo());
//                          entity.setDistributor(dto.getDistributor());
//                          entity.setOem(dto.getOem());
//                          entity.setItemType(dto.getItemType());
//                          entity.setQty(dto.getQty());
//                          entity.setUnitPrice(dto.getUnitPrice());
//                          entity.setTotalPrice(dto.getTotalPrice());
//                          
//                          
//                      it.setAnalyseItem(currentAnalyse + dto.getQty());
//                      it.setAnalyseItemCheck("Pending");
//                      
////                      }
//                    poItemRepository.save(it);          // save the update
//                  });
//            }
//              
//            
////            shubham new code ends here
//            
//            
//            return entity;
//        }).collect(Collectors.toList());
//
//        
//        System.out.println("ALL ENTITES ARE "+entities);
//        System.out.println("ALL ENTITES ARE "+entities);
//        System.out.println("ALL ENTITES ARE "+entities);
//        System.out.println("ALL ENTITES ARE "+entities);
//        repository.saveAll(entities);
//    }
    
    
    
    
    
    
    
    
//    keeping backup 
//    public void saveAll(List<ProductLineItemBifurcationDTO> items) {
//        List<ProductItemLineBifurcation> entities = items.stream().map(dto -> {
//        	ProductItemLineBifurcation entity = new ProductItemLineBifurcation();
//            entity.setGemNo(dto.getGemNo());
//            entity.setSno(dto.getSno());
//            entity.setDescription(dto.getDescription());
//            entity.setPartNo(dto.getPartNo());
//            entity.setModelNo(dto.getModelNo());
//            entity.setDistributor(dto.getDistributor());
//            entity.setOem(dto.getOem());
//            entity.setItemType(dto.getItemType());
//            entity.setQty(dto.getQty());
//            entity.setUnitPrice(dto.getUnitPrice());
//            entity.setTotalPrice(dto.getTotalPrice());
//            
////            shubham new code
//            
//            PurchaseOrder po = poRepository.findByPoNumber(dto.getGemNo()).orElse(null);
//
//            if (po != null) {
//                po.getProductDetails()                               // list<PurchaseOrderItem>
//                  .stream()
//                  .filter(it -> it.getSno() == dto.getSno())         // match by serial number
//                  .findFirst()
//                  .ifPresent(it -> {
//                      // increment analyseItem
//                      int currentAnalyse = it.getAnalyseItem() == null ? 0 : it.getAnalyseItem();
//                      if(currentAnalyse==it.getTotItem())
//                      {
//                    	  it.setAnalyseItemCheck("Done");
//                      }else {
//                      it.setAnalyseItem(currentAnalyse + dto.getQty());
//                      it.setAnalyseItemCheck("Pending");
//                      
//                      
//                      
//                      
//                      
//                      
//                      }
//                      // increment genItem
////                      int currentGen = it.getGenItem() == null ? 0 : it.getGenItem();
////                      it.setGenItem(currentGen + dto.getQty());
//
//                      poItemRepository.save(it);          // save the update
//                  });
//            }
//            
//            
//            
//            
////            shubham new code ends here
//            
//            
//            return entity;
//        }).collect(Collectors.toList());
//
//        
//        System.out.println("ALL ENTITES ARE "+entities);
//        System.out.println("ALL ENTITES ARE "+entities);
//        System.out.println("ALL ENTITES ARE "+entities);
//        System.out.println("ALL ENTITES ARE "+entities);
//        repository.saveAll(entities);
//    }
//    keeping backup end here
    
	@Autowired
	private OemRepository oemRepository;
	@Autowired
	private VendorRepository distributorRepository;
//    @Transactional
//    public void saveAll(List<ProductLineItemBifurcationDTO> items) {
//        List<PoAnalysis> entities = items.stream().map(dto -> {
//            PoAnalysis entity;
//
//            if (dto.getId() != null) {
//                Optional<PoAnalysis> optional = repository.findById(dto.getId());
//                if (optional.isPresent()) {
//                    entity = optional.get();
//                } else {
//                    System.out.println("⚠️ No entity found with ID: " + dto.getId());
//                    return null; // skip this entry
//                }
//            } else {
//                entity = new PoAnalysis();
//            }
//
//            PurchaseOrder po_number=poRepository.findByPoNumber(dto.getPoNumber())
//            		.orElseThrow(()-> new RuntimeException("Purchase Order not found"+dto.getPoNumber()));
//            
//            entity.setPoNumber(po_number);
//            entity.setSno(dto.getSno());
//            entity.setDescription(dto.getDescription());
//            entity.setPartNo(dto.getPartNo());
//            entity.setModelNo(dto.getModelNo());
//            String lastId = repository.findLastAnalyseItemId();
//			 int startId = (lastId != null) ? Integer.parseInt(lastId.substring(2)) + 1 : 1;
//			  AtomicInteger nextId = new AtomicInteger(startId);
//			   String newPOAnalyseId = "AI" + nextId.getAndIncrement();
//            entity.setAnalyseItemId(newPOAnalyseId);
//            
////            entity.setDistributor(dto.getDistributor());
////            entity.setOem(dto.getOem());
//            Oem oemRegister = oemRepository.findById(dto.getOemId())
//                    .orElseThrow(() -> new RuntimeException("OEM not found with id: " + dto.getOemId()));
//
//            entity.setOem(oemRegister);
//
//            Vendor distributorRegister = distributorRepository.findById(dto.getVendorId())
//                    .orElseThrow(() -> new RuntimeException("Vendor not found with id: " + dto.getVendorId()));
//
//            entity.setVendor(distributorRegister);
//            
//            
//            entity.setItemType(dto.getItemType());
//            entity.setQty(dto.getQty());
//            entity.setUnitPrice(dto.getUnitPrice());
//            entity.setTotalPrice(dto.getTotalPrice());
//
//            // Update PO logic (unchanged)
//            PurchaseOrder po = poRepository.findByPoNumber(dto.getPoNumber()).orElse(null);
//            if (po != null) {
//                Optional<PoItem> optionalItem = po.getProductDetails()
//                    .stream()
//                    .filter(it -> it.getSno() == dto.getSno())
//                    .findFirst();
//
//                if (optionalItem.isPresent()) {
//                    PoItem it = optionalItem.get();
//                    int currentAnalyse = it.getAnalyseItem() == null ? 0 : it.getAnalyseItem();
//                    int totalAnalyse = currentAnalyse + dto.getQty();
//                    it.setAnalyseItem(totalAnalyse);
////                    it.setAnalyseItemCheck(totalAnalyse >= it.getTotItem() ? "Done" : "Pending");
////                    it.setAnalyseItemCheck(totalAnalyse >= it.getTotItem() ? "Done" : "Pending");
//                    poItemRepository.save(it);
//                }
//            }
//
//            return entity;
//        }).filter(e -> e != null).collect(Collectors.toList());
//
//        repository.saveAll(entities);
//        System.out.println("Entities saved/updated:");
//        entities.forEach(System.out::println);
//    }
    
    
//    @Transactional
//    public void saveAnalysis(PoAnalysisRecevingDTO items,String poType) {
//    	
//    	if(poType.equalsIgnoreCase("Product"))
//    	{
//    		
//    		List<PoAnalysis> entities = items.stream().map(dto -> {
//                PoAnalysis entity;
//
//                if (dto.getId() != null) {
//                    Optional<PoAnalysis> optional = repository.findById(dto.getId());
//                    if (optional.isPresent()) {
//                        entity = optional.get();
//                    } else {
//                        System.out.println("⚠️ No entity found with ID: " + dto.getId());
//                        return null; // skip this entry
//                    }
//                } else {
//                    entity = new PoAnalysis();
//                }
//
//                PurchaseOrder po_number=poRepository.findByPoNumber(dto.getPoNumber())
//                		.orElseThrow(()-> new RuntimeException("Purchase Order not found"+dto.getPoNumber()));
//                
//                entity.setPoNumber(po_number);
//                entity.setSno(dto.getSno());
//                entity.setDescription(dto.getDescription());
//                entity.setPartNo(dto.getPartNo());
//                entity.setModelNo(dto.getModelNo());
//                String lastId = repository.findLastAnalyseItemId();
//    			 int startId = (lastId != null) ? Integer.parseInt(lastId.substring(2)) + 1 : 1;
//    			  AtomicInteger nextId = new AtomicInteger(startId);
//    			   String newPOAnalyseId = "AI" + nextId.getAndIncrement();
//                entity.setAnalyseItemId(newPOAnalyseId);
//                
////                entity.setDistributor(dto.getDistributor());
////                entity.setOem(dto.getOem());
//                Oem oemRegister = oemRepository.findById(dto.getOemId())
//                        .orElseThrow(() -> new RuntimeException("OEM not found with id: " + dto.getOemId()));
//
//                entity.setOem(oemRegister);
//
//                Vendor distributorRegister = distributorRepository.findById(dto.getVendorId())
//                        .orElseThrow(() -> new RuntimeException("Vendor not found with id: " + dto.getVendorId()));
//
//                entity.setVendor(distributorRegister);
//                
//                
//                entity.setItemType(dto.getItemType());
//                entity.setQty(dto.getQty());
//                entity.setUnitPrice(dto.getUnitPrice());
//                entity.setTotalPrice(dto.getTotalPrice());
//
//                // Update PO logic (unchanged)
//                PurchaseOrder po = poRepository.findByPoNumber(dto.getPoNumber()).orElse(null);
//                if (po != null) {
//                    Optional<PoItem> optionalItem = po.getProductDetails()
//                        .stream()
//                        .filter(it -> it.getSno() == dto.getSno())
//                        .findFirst();
//
//                    if (optionalItem.isPresent()) {
//                        PoItem it = optionalItem.get();
//                        int currentAnalyse = it.getAnalyseItem() == null ? 0 : it.getAnalyseItem();
//                        int totalAnalyse = currentAnalyse + dto.getQty();
//                        it.setAnalyseItem(totalAnalyse);
////                        it.setAnalyseItemCheck(totalAnalyse >= it.getTotItem() ? "Done" : "Pending");
////                        it.setAnalyseItemCheck(totalAnalyse >= it.getTotItem() ? "Done" : "Pending");
//                        poItemRepository.save(it);
//                    }
//                }
//
//                return entity;
//            }).filter(e -> e != null).collect(Collectors.toList());
//
//            repository.saveAll(entities);
//            System.out.println("Entities saved/updated:");
//            entities.forEach(System.out::println);
//    	}
//    	if(poType.equalsIgnoreCase("Amc")) {
//    		
//    	}
//    	if(poType.equalsIgnoreCase("Project"))
//    	{
//    		
//    	}
//    	
//        
//    }
    
    @Autowired
    private AnalysisPoRepository analysisRepo;
    
	@Autowired
	private AnalysisPoProductRepository analysisProductRepo;

	@Autowired
	private AnalysisPoAmcRepository analysisAmcRepo;
//
//	@Transactional
//	public void saveAnalysis(PoAnalysisRecevingDTO dto, String poType) {
//
//		PurchaseOrder po = poRepository.findByPoNumber(dto.getPoNumber())
//				.orElseThrow(() -> new RuntimeException("Purchase Order not found: " + dto.getPoNumber()));
//
//		AnalysisPo analysisPo = new AnalysisPo();
//
//		String lastAnalysisId = analysisRepo.findLastAnalysisId();
//		int startAnalysisId = (lastAnalysisId != null) ? Integer.parseInt(lastAnalysisId.substring(1)) + 1 : 1;
//		AtomicInteger nextAnalysisId = new AtomicInteger(startAnalysisId);
//		String newPOAmcItemId = "A" + nextAnalysisId.getAndIncrement();
//		analysisPo.setAnalysisId(newPOAmcItemId);
//
//		PurchaseOrder po_number = poRepository.findByPoNumber(dto.getPoNumber())
//				.orElseThrow(() -> new RuntimeException("Purchase Order not found" + dto.getPoNumber()));
//
//		analysisPo.setPoNumber(po_number);
//		analysisPo.setAllowChanges(dto.getAllowChanges());
//
//		if (poType.equalsIgnoreCase("Product") || poType.equalsIgnoreCase("Project")) {
//			String lastIdProductAnalysis = analysisProductRepo.findLastAnalysisProductItemId();
//			int startIdProductAnalysis = (lastIdProductAnalysis != null)
//					? Integer.parseInt(lastIdProductAnalysis.substring(2)) + 1
//					: 1;
//			AtomicInteger nextProductId = new AtomicInteger(startIdProductAnalysis);
//
//			List<AnalysisPoProduct> products = dto.getProducts().stream().map(itemDto -> {
//				AnalysisPoProduct product = new AnalysisPoProduct();
//
//				product.setItemId("AP" + nextProductId.getAndIncrement());
//
//				product.setSno(itemDto.getSno());
//				product.setDescription(itemDto.getDescription());
//				product.setPartNo(itemDto.getPartNo());
//				product.setModelNo(itemDto.getModelNo());
//					
//				PoItem poItem = poItemRepository.findById(itemDto.getPoItemId())
//						.orElseThrow(() -> new RuntimeException("Po Item not found with id: " + itemDto.getPoItemId()));
//
//				product.setPoItem(poItem);
//				
//				Oem oem = oemRepository.findById(itemDto.getOemId()).orElse(null);
//				product.setOem(oem);
//
//				Vendor vendor = distributorRepository.findById(itemDto.getVendorId()).orElse(null);
//				product.setVendor(vendor);	
//
//				product.setItemType(itemDto.getItemType());
//				product.setQty(itemDto.getQty());
//				product.setUnitPrice(itemDto.getUnitPrice());
//				product.setTaxPer(Integer.parseInt( itemDto.getTaxPer()));
//				product.setTaxValue(Double.parseDouble( itemDto.getTaxValue()));
//				
//				product.setTotalPrice(itemDto.getTotalPrice());
//				
//				product.setGrandTotal(Double.parseDouble( itemDto.getGrandTotal()));
////				product.setAnalysisStatus("S");
//
//				
//
//				product.setAnalysisPO(analysisPo); // 🔗 link parent
//
//				// Update PO Items logic
//				po.getProductDetails().stream().filter(it -> it.getSno() == itemDto.getSno()).findFirst()
//						.ifPresent(it -> {
//							int currentAnalyse = it.getAnalyseItem() == null ? 0 : it.getAnalyseItem();
//							int totalAnalyse = currentAnalyse + itemDto.getQty();
//							it.setAnalyseItem(totalAnalyse);
//							poItemRepository.save(it);
//						});
//
//				return product;
//			}).collect(Collectors.toList());
//
//			analysisPo.setProducts(products);
////            analysisRepo.save(analysisPo);  // cascade saves children
//			System.out.println("✅ Products saved under AnalysisPo: " + analysisPo.getAnalysisId());
//		}
//
//		if (poType.equalsIgnoreCase("Amc") || poType.equalsIgnoreCase("Project")) {
//			String lastIdAmcAnalysis = analysisAmcRepo.findLastAnalysisAmcItemId();
//			int startIdAmcAnalysis = (lastIdAmcAnalysis != null) ? Integer.parseInt(lastIdAmcAnalysis.substring(2)) + 1
//					: 1;
//			AtomicInteger nextAmcId = new AtomicInteger(startIdAmcAnalysis);
//
//			List<AnalysisPoAmc> amcs = dto.getServices().stream().map(itemDto -> {
//				AnalysisPoAmc amc = new AnalysisPoAmc();
//
//				amc.setItemId("AS" + nextAmcId.getAndIncrement());
//				amc.setSno(itemDto.getSno());
//				amc.setDescription(itemDto.getDescription());
//				amc.setStartDate(itemDto.getStartDate());
//				amc.setEndDate(itemDto.getEndDate());
//				amc.setOwn(itemDto.isOwn());
//				amc.setTaxPer(Integer.parseInt( itemDto.getTaxPer()));
//				amc.setTaxValue(Double.parseDouble( itemDto.getTaxValue()));
//				amc.setGrandTotal(Double.parseDouble( itemDto.getGrandTotal()));
//				
//
//				PoItemAmc poItemAmc = poItemAmcRepository.findById(itemDto.getPoItemId())
//						.orElseThrow(() -> new RuntimeException("Po Item not found with id: " + itemDto.getPoItemId()));
//				amc.setPoItemAmc(poItemAmc);
//
//				Oem oem = null;
//				if (itemDto.getOemId() != null) {
//					oem = oemRepository.findById(itemDto.getOemId()).orElse(null);
//				}
//
//				amc.setOem(oem);
//
//				Vendor vendor = null;
//				if (itemDto.getVendorId() != null) {
//					vendor = distributorRepository.findById(itemDto.getVendorId()).orElse(null);
//				}
//
//				amc.setDistributor(vendor);
//
//				amc.setItemType(itemDto.getItemType());
//				amc.setQty(itemDto.getQty());
//				amc.setUnitPrice(itemDto.getUnitPrice());
//				amc.setTotalPrice(itemDto.getTotalPrice());
////				amc.setAnalysisStatus("S");
//
//				amc.setAnalysisPO(analysisPo); // 🔗 link parent
//				return amc;
//			}).collect(Collectors.toList());
//
//			analysisPo.setAmcs(amcs);
////            analysisRepo.save(analysisPo);
//			System.out.println("✅ AMCs saved under AnalysisPo: " + analysisPo.getAnalysisId());
//		}
//
//		analysisRepo.save(analysisPo);
//		
//		
//		
//
//		// ✅ After saving, check completion for Product items
//		if (poType.equalsIgnoreCase("Product") ) {
//		    // Get all po_item_ids from purchase_order
//		    List<String> poItemIds = po.getProductDetails()
//		                             .stream()
//		                             .map(PoItem::getPoItemId)
//		                             .collect(Collectors.toList());
//
//		    // Get all po_item_ids already saved in analysis
//		    List<String> analysedPoItemIds = analysisPo.getProducts()
//		                                             .stream()
//		                                             .map(p -> p.getPoItem().getPoItemId())
//		                                             .collect(Collectors.toList());
//
//		    boolean allPresent = poItemIds.stream().allMatch(analysedPoItemIds::contains);
//		    if(allPresent)
//		    {
//		    	analysisPo.setAnalysisStatus("C");
//		    	po.setStatus("ALC");
//		    }
//		    else {
//		    	analysisPo.setAnalysisStatus("S");
//		    	po.setStatus("ALS");
//			}
//		    
////		    analysisPo.setAnalysisStatus(allPresent ? "C" : "S");
//		}
//
//		// ✅ After saving, check completion for AMC items
//		if (poType.equalsIgnoreCase("Amc") ) {
//		    List<String> poAmcItemIds = po.getAmcDetails()
//		                                .stream()
//		                                .map(PoItemAmc::getPoItemId)
//		                                .collect(Collectors.toList());
//
//		    List<String> analysedAmcItemIds = analysisPo.getAmcs()
//		                                              .stream()
//		                                              .map(a -> a.getPoItemAmc().getPoItemId())
//		                                              .collect(Collectors.toList());
//
//		    boolean allPresent = poAmcItemIds.stream().allMatch(analysedAmcItemIds::contains);
//
////		    analysisPo.setAnalysisStatus(allPresent ? "C" : "S");
//		    if(allPresent)
//		    {
//		    	analysisPo.setAnalysisStatus("C");
//		    	po.setStatus("ALC");
//		    }
//		    else {
//		    	analysisPo.setAnalysisStatus("S");
//		    	po.setStatus("ALS");
//			}
//		}
//		
//		
////		now for project
//		if (poType.equalsIgnoreCase("Project")) {
//		List<String> poItemIds = po.getProductDetails()
//                 .stream()
//                 .map(PoItem::getPoItemId)
//                 .collect(Collectors.toList());
//
//			// Get all po_item_ids already saved in analysis
//		List<String> analysedPoItemIds = analysisPo.getProducts()
//                                 .stream()
//                                 .map(p -> p.getPoItem().getPoItemId())
//                                 .collect(Collectors.toList());
//
//		List<String> poAmcItemIds = po.getAmcDetails()
//				.stream()
//				.map(PoItemAmc::getPoItemId)
//				.collect(Collectors.toList());
//
//		List<String> analysedPoAmcItemIds = analysisPo.getAmcs()
//				.stream()
//				.map(a -> a.getPoItemAmc().getPoItemId())
//				.collect(Collectors.toList());
//		boolean allProductPresent = poItemIds.stream().allMatch(analysedPoItemIds::contains);
//		boolean allAmcPresent = poAmcItemIds.stream().allMatch(analysedPoAmcItemIds::contains);
//
//		boolean allPresent = allProductPresent && allAmcPresent;
//
//
//			//boolean allPresent = poItemIds.stream().allMatch(analysedPoItemIds::contains);
//		if(allPresent)
//		{
//			analysisPo.setAnalysisStatus("C");
//			po.setStatus("ALC");
//		}
//		else {
//				analysisPo.setAnalysisStatus("S");
//				po.setStatus("ALS");
//
//		}
//		}
//
//
//
//
//		
//		
//             
//
//		// 🔄 Save status update
//		analysisRepo.save(analysisPo);
//		
//	}
	
//	[[[[[[[[[[[[[[[[[[new code]]]]]]]]]]]]]]]]]]
	
	@Autowired
	private MergePoItemRepository mergePoItemRepository;
	
	@Autowired
	private AnalysisJobWorkRepository analysisJobWorkRepo;
	
	public void saveAnalysis(PoAnalysisRecevingDTO dto, String poType) {

        // 1. Retrieve Purchase Order
        PurchaseOrder po = poRepository.findByPoNumber(dto.getPoNumber())
                .orElseThrow(() -> new RuntimeException("Purchase Order not found: " + dto.getPoNumber()));

        AnalysisPo analysisPo = new AnalysisPo();

        // 2. Generate Analysis ID (A1, A2, etc.)
        String lastAnalysisId = analysisRepo.findLastAnalysisId();
        int startAnalysisId = (lastAnalysisId != null) ? Integer.parseInt(lastAnalysisId.substring(1)) + 1 : 1;
        AtomicInteger nextAnalysisId = new AtomicInteger(startAnalysisId);
        String newPOAmcItemId = "A" + nextAnalysisId.getAndIncrement();
        analysisPo.setAnalysisId(newPOAmcItemId);

        // Retrieve PO again (original code had a redundant find)
        PurchaseOrder po_number = poRepository.findByPoNumber(dto.getPoNumber())
                .orElseThrow(() -> new RuntimeException("Purchase Order not found" + dto.getPoNumber()));

        analysisPo.setPoNumber(po_number);
        analysisPo.setAllowChanges(dto.getAllowChanges());

        // --- SECTION 1: PRODUCT/PROJECT ANALYSIS ---
        if (poType.equalsIgnoreCase("Product") || poType.equalsIgnoreCase("Project")) {
            String lastIdProductAnalysis = analysisProductRepo.findLastAnalysisProductItemId();
            int startIdProductAnalysis = (lastIdProductAnalysis != null)
                    ? Integer.parseInt(lastIdProductAnalysis.substring(2)) + 1
                    : 1;
            AtomicInteger nextProductId = new AtomicInteger(startIdProductAnalysis);

            List<AnalysisPoProduct> products = dto.getProducts().stream().map(itemDto -> {
                AnalysisPoProduct product = new AnalysisPoProduct();

                product.setItemId("AP" + nextProductId.getAndIncrement());

                product.setSno(itemDto.getSno());
                product.setDescription(itemDto.getDescription());
                product.setPartNo(itemDto.getPartNo());
                product.setModelNo(itemDto.getModelNo());
                
                // ⭐ START OF UPDATED LOGIC FOR PO ITEM RETRIEVAL ⭐
                PoItem poItem = poItemRepository.findById(itemDto.getPoItemId()).orElse(null);

                if (poItem == null) {
                    // Check if the item was merged
                    MergePoItem mergedItem = mergePoItemRepository.findByPoItemId(itemDto.getPoItemId()).orElse(null);

                    if (mergedItem != null) {
                        // Item was merged. Retrieve the final, active PoItem using the combined ID.
                        String combinedId = mergedItem.getCombinedPoItemId();
                        
                        poItem = poItemRepository.findById(combinedId)
                                .orElseThrow(() -> new RuntimeException(
                                        "Merged PO Item (ID: " + combinedId + ") not found in active Po Items for analysis."));
                    } else {
                        // Not found in standard table and not found as merged. Throw original error.
                        throw new RuntimeException("Po Item not found with id: " + itemDto.getPoItemId());
                    }
                }
                
                product.setPoItem(poItem);
                // ⭐ END OF UPDATED LOGIC ⭐
                
                Oem oem = oemRepository.findById(itemDto.getOemId()).orElse(null);
                product.setOem(oem);

                Vendor vendor = distributorRepository.findById(itemDto.getVendorId()).orElse(null);
                product.setVendor(vendor);	

                product.setItemType(itemDto.getItemType());
                product.setQty(itemDto.getQty());
                product.setUnitPrice(itemDto.getUnitPrice());
                // Handle type conversions
                product.setTaxPer(Integer.parseInt( itemDto.getTaxPer()));
                product.setTaxValue(Double.parseDouble( itemDto.getTaxValue()));
                
                product.setTotalPrice(itemDto.getTotalPrice());
                
                product.setGrandTotal(Double.parseDouble( itemDto.getGrandTotal()));

                product.setAnalysisPO(analysisPo); // 🔗 link parent

                // Update PO Items analyseItem count
                po.getProductDetails().stream().filter(it -> it.getSno() == itemDto.getSno()).findFirst()
                        .ifPresent(it -> {
                            int currentAnalyse = it.getAnalyseItem() == null ? 0 : it.getAnalyseItem();
                            int totalAnalyse = currentAnalyse + itemDto.getQty();
                            it.setAnalyseItem(totalAnalyse);
                            poItemRepository.save(it);
                        });

                return product;
            }).collect(Collectors.toList());

            analysisPo.setProducts(products);
            System.out.println("✅ Products saved under AnalysisPo: " + analysisPo.getAnalysisId());
        }

        // --- SECTION 2: AMC/PROJECT ANALYSIS ---
        if (poType.equalsIgnoreCase("Amc") || poType.equalsIgnoreCase("Project")) {
            String lastIdAmcAnalysis = analysisAmcRepo.findLastAnalysisAmcItemId();
            int startIdAmcAnalysis = (lastIdAmcAnalysis != null) ? Integer.parseInt(lastIdAmcAnalysis.substring(2)) + 1
                    : 1;
            AtomicInteger nextAmcId = new AtomicInteger(startIdAmcAnalysis);

            List<AnalysisPoAmc> amcs = dto.getServices().stream().map(itemDto -> {
                AnalysisPoAmc amc = new AnalysisPoAmc();

                amc.setItemId("AS" + nextAmcId.getAndIncrement());
                amc.setSno(itemDto.getSno());
                amc.setDescription(itemDto.getDescription());
                amc.setStartDate(itemDto.getStartDate());
                amc.setEndDate(itemDto.getEndDate());
                amc.setOwn(itemDto.isOwn());
                // Handle type conversions
                amc.setTaxPer(Integer.parseInt( itemDto.getTaxPer()));
                amc.setTaxValue(Double.parseDouble( itemDto.getTaxValue()));
                amc.setGrandTotal(Double.parseDouble( itemDto.getGrandTotal()));
                

                PoItemAmc poItemAmc = poItemAmcRepository.findById(itemDto.getPoItemId())
                        .orElseThrow(() -> new RuntimeException("Po Item not found with id: " + itemDto.getPoItemId()));
                amc.setPoItemAmc(poItemAmc);

                Oem oem = null;
                if (itemDto.getOemId() != null) {
                    oem = oemRepository.findById(itemDto.getOemId()).orElse(null);
                }

                amc.setOem(oem);

                Vendor vendor = null;
                if (itemDto.getVendorId() != null) {
                    vendor = distributorRepository.findById(itemDto.getVendorId()).orElse(null);
                }

                amc.setDistributor(vendor);

                amc.setItemType(itemDto.getItemType());
                amc.setQty(itemDto.getQty());
                amc.setUnitPrice(itemDto.getUnitPrice());
                amc.setTotalPrice(itemDto.getTotalPrice());

                amc.setAnalysisPO(analysisPo); // 🔗 link parent
                return amc;
            }).collect(Collectors.toList());

            analysisPo.setAmcs(amcs);
            System.out.println("✅ AMCs saved under AnalysisPo: " + analysisPo.getAnalysisId());
        }

     // --- SECTION 3: JOB WORK / PROJECT ANALYSIS ---
        if (poType.equalsIgnoreCase("Project") && dto.getJobWorks() != null && !dto.getJobWorks().isEmpty()) {

            String lastIdJobWork = analysisJobWorkRepo.findLastAnalysisJobWorkId();
            int startIdJobWork = (lastIdJobWork != null)
                    ? Integer.parseInt(lastIdJobWork.substring(2)) + 1
                    : 1;
            AtomicInteger nextJobId = new AtomicInteger(startIdJobWork);

            List<AnalysisJobWork> jobWorks = dto.getJobWorks().stream().map(j -> {
                AnalysisJobWork jw = new AnalysisJobWork();

                jw.setJobWorkId("AJ" + nextJobId.getAndIncrement());
                jw.setSno(j.getSno());
                jw.setDescription(j.getDescription());
                jw.setTentativeStartDate(j.getStartDate());
                jw.setTentativeDate(j.getEndDate());
                jw.setEstimatedPrice(j.getEstimatedCost());
                
                jw.setAnalysisPO(analysisPo);  // parent link
                return jw;
            }).collect(Collectors.toList());

            analysisPo.setJobWorks(jobWorks);
            System.out.println("🟢 Job Work saved under AnalysisPo: " + analysisPo.getAnalysisId());
        }

        // 3. Initial Save of AnalysisPo (saves children via cascade)
        analysisRepo.save(analysisPo);
        
        // --- SECTION 3: STATUS UPDATES ---

        // ✅ After saving, check completion for Product items
        if (poType.equalsIgnoreCase("Product") ) {
             // Get all po_item_ids from purchase_order
             List<String> poItemIds = po.getProductDetails()
                                     .stream()
                                     .map(PoItem::getPoItemId)
                                     .collect(Collectors.toList());

             // Get all po_item_ids already saved in analysis
             List<String> analysedPoItemIds = analysisPo.getProducts()
                                                     .stream()
                                                     .map(p -> p.getPoItem().getPoItemId())
                                                     .collect(Collectors.toList());

             boolean allPresent = poItemIds.stream().allMatch(analysedPoItemIds::contains);
             
             if(allPresent) {
                 analysisPo.setAnalysisStatus("C"); // Complete
                 po.setStatus("ALC"); // Analysis Complete
             } else {
                 analysisPo.setAnalysisStatus("S"); // Saved/Partial
                 po.setStatus("ALS"); // Analysis Saved/Partial
             }
        }

        // ✅ After saving, check completion for AMC items
        if (poType.equalsIgnoreCase("Amc") ) {
             List<String> poAmcItemIds = po.getAmcDetails()
                                         .stream()
                                         .map(PoItemAmc::getPoItemId)
                                         .collect(Collectors.toList());

             List<String> analysedAmcItemIds = analysisPo.getAmcs()
                                                     .stream()
                                                     .map(a -> a.getPoItemAmc().getPoItemId())
                                                     .collect(Collectors.toList());

             boolean allPresent = poAmcItemIds.stream().allMatch(analysedAmcItemIds::contains);

             if(allPresent) {
                 analysisPo.setAnalysisStatus("C");
                 po.setStatus("ALC");
             } else {
                 analysisPo.setAnalysisStatus("S");
                 po.setStatus("ALS");
             }
        }
        
        // ✅ After saving, check completion for Project items (Product & AMC)
        if (poType.equalsIgnoreCase("Project")) {
            List<String> poItemIds = po.getProductDetails()
                     .stream()
                     .map(PoItem::getPoItemId)
                     .collect(Collectors.toList());

            List<String> analysedPoItemIds = analysisPo.getProducts()
                                     .stream()
                                     .map(p -> p.getPoItem().getPoItemId())
                                     .collect(Collectors.toList());

            List<String> poAmcItemIds = po.getAmcDetails()
                    .stream()
                    .map(PoItemAmc::getPoItemId)
                    .collect(Collectors.toList());

            List<String> analysedPoAmcItemIds = analysisPo.getAmcs()
                    .stream()
                    .map(a -> a.getPoItemAmc().getPoItemId())
                    .collect(Collectors.toList());
                    
            // A Project is complete only if ALL products AND ALL AMCs are present
            boolean allProductPresent = poItemIds.stream().allMatch(analysedPoItemIds::contains);
            boolean allAmcPresent = poAmcItemIds.stream().allMatch(analysedPoAmcItemIds::contains);

            boolean allPresent = allProductPresent && allAmcPresent;

            if(allPresent) {
                analysisPo.setAnalysisStatus("C");
                po.setStatus("ALC");
            } else {
                analysisPo.setAnalysisStatus("S");
                po.setStatus("ALS");
            }
        }

        // 4. Final Save of AnalysisPo (persists status updates)
        analysisRepo.save(analysisPo);
        
    }
    
    @Transactional
    	public void updateAnalysis(PoAnalysisUpdatingDTO dto, String poType) {

        // 🔹 Get PO from DB
        PurchaseOrder po = poRepository.findByPoNumber(dto.getPoNumber())
                .orElseThrow(() -> new RuntimeException("Purchase Order not found: " + dto.getPoNumber()));

        // 🔹 Create / Get AnalysisPo
//        AnalysisPo analysisPo = new AnalysisPo();
        AnalysisPo analysisPo = analysisRepo.findById(dto.getAnalysisId()).orElse(null);

        String lastAnalysisId = analysisRepo.findLastAnalysisId();
	    int startAnalysisId  = (lastAnalysisId != null) ? Integer.parseInt(lastAnalysisId.substring(1)) + 1 : 1;
	    AtomicInteger nextAnalysisId = new AtomicInteger(startAnalysisId);
	    String newPOAmcItemId = "A" + nextAnalysisId.getAndIncrement();
//	    analysisPo.setAnalysisId(newPOAmcItemId);
	    PurchaseOrder po_number=poRepository.findByPoNumber(dto.getPoNumber())
        		.orElseThrow(()-> new RuntimeException("Purchase Order not found"+dto.getPoNumber()));
        
	    analysisPo.setPoNumber(po_number);
	    analysisPo.setAllowChanges(dto.getAllowChanges());

//        if (poType.equalsIgnoreCase("Product")|| poType.equalsIgnoreCase("Project")) {
        	if (poType.equalsIgnoreCase("Product")) {
        	 String lastIdProductAnalysis = analysisProductRepo.findLastAnalysisProductItemId();
			    int startIdProductAnalysis  = (lastIdProductAnalysis != null) ? Integer.parseInt(lastIdProductAnalysis.substring(2)) + 1 : 1;
			    AtomicInteger nextProductId = new AtomicInteger(startIdProductAnalysis);

			    try {
			    	analysisProductRepo.deleteAll(analysisPo.getProducts());
			    	analysisProductRepo.flush();
			    	analysisPo.getProducts().clear();
			    } catch (Exception e) {
			        e.printStackTrace();
			        analysisPo.setProducts(null);
			    }
			    
            List<AnalysisPoProduct> products = dto.getProducts().stream().map(itemDto -> {
                AnalysisPoProduct product = new AnalysisPoProduct();

                
                
                product.setItemId("AP" + nextProductId.getAndIncrement());
                
                product.setSno(itemDto.getSno());
                product.setDescription(itemDto.getDescription());
                product.setPartNo(itemDto.getPartNo());
                product.setModelNo(itemDto.getModelNo());
                PoItem poItem = poItemRepository.findById(itemDto.getPoItemId())
                        .orElseThrow(() -> new RuntimeException("Po Item not found with id: " + itemDto.getPoItemId()));


                product.setPoItem(poItem);
                product.setTaxPer(Integer.parseInt( itemDto.getTaxPer()));
				product.setTaxValue(Double.parseDouble( itemDto.getTaxValue()));
				product.setGrandTotal(Double.parseDouble( itemDto.getGrandTotal()));
				

                // OEM
                Oem oem = oemRepository.findById(itemDto.getOemId())
                        .orElseThrow(() -> new RuntimeException("OEM not found with id: " + itemDto.getOemId()));
                product.setOem(oem);

                // Vendor
                Vendor vendor = distributorRepository.findByVendorId(itemDto.getVendorId());
                
//                        .orElseThrow(() -> new RuntimeException("Vendor not found with id: " + itemDto.getVendorId()));
                product.setVendor(vendor);

                product.setItemType(itemDto.getItemType());
                product.setQty(itemDto.getQty());
                product.setUnitPrice(itemDto.getUnitPrice());
                product.setTotalPrice(itemDto.getTotalPrice());

                product.setAnalysisPO(analysisPo); // 🔗 link parent

                // Update PO Items logic
                po.getProductDetails().stream()
                    .filter(it -> it.getSno() == itemDto.getSno())
                    .findFirst()
                    .ifPresent(it -> {
                        int currentAnalyse = it.getAnalyseItem() == null ? 0 : it.getAnalyseItem();
                        int totalAnalyse = currentAnalyse + itemDto.getQty();
                        it.setAnalyseItem(totalAnalyse);
                        poItemRepository.save(it);
                    });

                return product;
            }).collect(Collectors.toList());

//            analysisPo.setProducts(products);
            analysisPo.getProducts().addAll(products);
            analysisRepo.save(analysisPo);  // cascade saves children
            System.out.println("✅ Products saved under AnalysisPo: " + analysisPo.getAnalysisId());
        }

//        if (poType.equalsIgnoreCase("Amc")|| poType.equalsIgnoreCase("Project")) {
        	if (poType.equalsIgnoreCase("Amc")) {
        	 String lastIdAmcAnalysis = analysisAmcRepo.findLastAnalysisAmcItemId();
			    int startIdAmcAnalysis  = (lastIdAmcAnalysis != null) ? Integer.parseInt(lastIdAmcAnalysis.substring(2)) + 1 : 1;
			    AtomicInteger nextAmcId = new AtomicInteger(startIdAmcAnalysis);
        	
			    try {
			    	analysisAmcRepo.deleteAll(analysisPo.getAmcs());
			    	analysisAmcRepo.flush();
			    	analysisPo.getAmcs().clear();
			    	
//			    	analysisPo.getAmcs().removeIf(amc -> true); // removes all, safely
			    } catch (Exception e) {
			        e.printStackTrace();
			        analysisPo.setAmcs(null);
			    }
			    
            List<AnalysisPoAmc> amcs = dto.getServices().stream().map(itemDto -> {
                AnalysisPoAmc amc = new AnalysisPoAmc();

             
                amc.setItemId("AS" + nextAmcId.getAndIncrement());
                amc.setSno(itemDto.getSno());
                amc.setDescription(itemDto.getDescription());
                amc.setStartDate(itemDto.getStartDate());
                amc.setEndDate(itemDto.getEndDate());
                amc.setOwn(itemDto.isOwn());
                
                amc.setTaxPer(Integer.parseInt( itemDto.getTaxPer()));
                amc.setTaxValue(Double.parseDouble( itemDto.getTaxValue()));
                amc.setGrandTotal(Double.parseDouble( itemDto.getGrandTotal()));
				
                
                PoItemAmc poItemAmc = poItemAmcRepository.findById(itemDto.getPoItemId())
                        .orElseThrow(() -> new RuntimeException("Po Item not found with id: " + itemDto.getPoItemId()));
                amc.setPoItemAmc(poItemAmc);

                Oem oem = null;
                if (itemDto.getOemId() != null) {
                    oem = oemRepository.findById(itemDto.getOemId()).orElse(null);
                }

                amc.setOem(oem);

                Vendor vendor=null;
                if (itemDto.getVendorId() != null) {
                    vendor = distributorRepository.findById(itemDto.getVendorId()).orElse(null);
                }

                amc.setDistributor(vendor);

                amc.setItemType(itemDto.getItemType());
                amc.setQty(itemDto.getQty());
                amc.setUnitPrice(itemDto.getUnitPrice());
                amc.setTotalPrice(itemDto.getTotalPrice());

                amc.setAnalysisPO(analysisPo); // 🔗 link parent
                return amc;
            }).collect(Collectors.toList());

//            analysisPo.setAmcs(amcs);
            analysisPo.getAmcs().addAll(amcs);
            analysisRepo.save(analysisPo);
            System.out.println("✅ AMCs saved under AnalysisPo: " + analysisPo.getAnalysisId());
        }


		// ✅ After saving, check completion for Product items
//		if (poType.equalsIgnoreCase("Product") || poType.equalsIgnoreCase("Project")) {
			if (poType.equalsIgnoreCase("Product") ) {
		    // Get all po_item_ids from purchase_order
		    List<String> poItemIds = po.getProductDetails()
		                             .stream()
		                             .map(PoItem::getPoItemId)
		                             .collect(Collectors.toList());

		    // Get all po_item_ids already saved in analysis
		    List<String> analysedPoItemIds = analysisPo.getProducts()
		                                             .stream()
		                                             .map(p -> p.getPoItem().getPoItemId())
		                                             .collect(Collectors.toList());

		    boolean allPresent = poItemIds.stream().allMatch(analysedPoItemIds::contains);
		    if(allPresent)
		    {
		    	analysisPo.setAnalysisStatus("C");
		    	po.setStatus("ALC");
		    }
		    else {
		    	analysisPo.setAnalysisStatus("S");
		    	po.setStatus("ALS");
			}
		    
//		    analysisPo.setAnalysisStatus(allPresent ? "C" : "S");
		}

		// ✅ After saving, check completion for AMC items
		if (poType.equalsIgnoreCase("Amc") ) {
		    List<String> poAmcItemIds = po.getAmcDetails()
		                                .stream()
		                                .map(PoItemAmc::getPoItemId)
		                                .collect(Collectors.toList());

		    List<String> analysedAmcItemIds = analysisPo.getAmcs()
		                                              .stream()
		                                              .map(a -> a.getPoItemAmc().getPoItemId())
		                                              .collect(Collectors.toList());

		    boolean allPresent = poAmcItemIds.stream().allMatch(analysedAmcItemIds::contains);

//		    analysisPo.setAnalysisStatus(allPresent ? "C" : "S");
		    if(allPresent)
		    {
		    	analysisPo.setAnalysisStatus("C");
		    	po.setStatus("ALC");
		    }
		    else {
		    	analysisPo.setAnalysisStatus("S");
		    	po.setStatus("ALS");
			}
		}

		// 🔄 Save status update
		analysisRepo.save(analysisPo);
    }
    
    
    @Transactional
	public void updateAnalysisProject(PoAnalysisUpdatingDTO dto, String poType) {

    	System.out.println("hihihihihihihih");
    // 🔹 Get PO from DB
    PurchaseOrder po = poRepository.findByPoNumber(dto.getPoNumber())
            .orElseThrow(() -> new RuntimeException("Purchase Order not found: " + dto.getPoNumber()));

    // 🔹 Create / Get AnalysisPo
//    AnalysisPo analysisPo = new AnalysisPo();
    AnalysisPo analysisPo = analysisRepo.findById(dto.getAnalysisId()).orElse(null);

    String lastAnalysisId = analysisRepo.findLastAnalysisId();
    int startAnalysisId  = (lastAnalysisId != null) ? Integer.parseInt(lastAnalysisId.substring(1)) + 1 : 1;
    AtomicInteger nextAnalysisId = new AtomicInteger(startAnalysisId);
    String newPOAmcItemId = "A" + nextAnalysisId.getAndIncrement();
//    analysisPo.setAnalysisId(newPOAmcItemId);
    PurchaseOrder po_number=poRepository.findByPoNumber(dto.getPoNumber())
    		.orElseThrow(()-> new RuntimeException("Purchase Order not found"+dto.getPoNumber()));
    
    analysisPo.setPoNumber(po_number);

   
    	 String lastIdProductAnalysis = analysisProductRepo.findLastAnalysisProductItemId();
		    int startIdProductAnalysis  = (lastIdProductAnalysis != null) ? Integer.parseInt(lastIdProductAnalysis.substring(2)) + 1 : 1;
		    AtomicInteger nextProductId = new AtomicInteger(startIdProductAnalysis);

		    try {
		    	analysisProductRepo.deleteAll(analysisPo.getProducts());
		    	analysisProductRepo.flush();
		    	analysisPo.getProducts().clear();
		    } catch (Exception e) {
		        e.printStackTrace();
		        analysisPo.setProducts(null);
		    }
		    
        List<AnalysisPoProduct> products = dto.getProducts().stream().map(itemDto -> {
            AnalysisPoProduct product = new AnalysisPoProduct();

            
            
            product.setItemId("AP" + nextProductId.getAndIncrement());
            
            product.setSno(itemDto.getSno());
            product.setDescription(itemDto.getDescription());
            product.setPartNo(itemDto.getPartNo());
            product.setModelNo(itemDto.getModelNo());
            
            product.setTaxPer(Integer.parseInt( itemDto.getTaxPer()));
			product.setTaxValue(Double.parseDouble( itemDto.getTaxValue()));
            PoItem poItem = poItemRepository.findById(itemDto.getPoItemId())
                    .orElseThrow(() -> new RuntimeException("Po Item not found with id: " + itemDto.getPoItemId()));


            product.setPoItem(poItem);

            // OEM
            Oem oem = oemRepository.findById(itemDto.getOemId())
                    .orElseThrow(() -> new RuntimeException("OEM not found with id: " + itemDto.getOemId()));
            product.setOem(oem);

            // Vendor
            Vendor vendor = distributorRepository.findByVendorId(itemDto.getVendorId());
            
//                    .orElseThrow(() -> new RuntimeException("Vendor not found with id: " + itemDto.getVendorId()));
            product.setVendor(vendor);

            product.setItemType(itemDto.getItemType());
            product.setQty(itemDto.getQty());
            product.setUnitPrice(itemDto.getUnitPrice());
            product.setTotalPrice(itemDto.getTotalPrice());
            product.setGrandTotal(Double.parseDouble( itemDto.getGrandTotal()));

            product.setAnalysisPO(analysisPo); // 🔗 link parent

            // Update PO Items logic
            po.getProductDetails().stream()
                .filter(it -> it.getSno() == itemDto.getSno())
                .findFirst()
                .ifPresent(it -> {
                    int currentAnalyse = it.getAnalyseItem() == null ? 0 : it.getAnalyseItem();
                    int totalAnalyse = currentAnalyse + itemDto.getQty();
                    it.setAnalyseItem(totalAnalyse);
                    poItemRepository.save(it);
                });

            return product;
        }).collect(Collectors.toList());

//        analysisPo.setProducts(products);
        analysisPo.getProducts().addAll(products);
//        analysisRepo.save(analysisPo);  // cascade saves children
        System.out.println("✅ Products saved under AnalysisPo: " + analysisPo.getAnalysisId());
   

    	 String lastIdAmcAnalysis = analysisAmcRepo.findLastAnalysisAmcItemId();
		    int startIdAmcAnalysis  = (lastIdAmcAnalysis != null) ? Integer.parseInt(lastIdAmcAnalysis.substring(2)) + 1 : 1;
		    AtomicInteger nextAmcId = new AtomicInteger(startIdAmcAnalysis);
    	
		    try {
		    	analysisAmcRepo.deleteAll(analysisPo.getAmcs());
		    	analysisAmcRepo.flush();
		    	analysisPo.getAmcs().clear();
		    	
//		    	analysisPo.getAmcs().removeIf(amc -> true); // removes all, safely
		    } catch (Exception e) {
		        e.printStackTrace();
		        analysisPo.setAmcs(null);
		    }
		    
        List<AnalysisPoAmc> amcs = dto.getServices().stream().map(itemDto -> {
            AnalysisPoAmc amc = new AnalysisPoAmc();

         
            amc.setItemId("AS" + nextAmcId.getAndIncrement());
            amc.setSno(itemDto.getSno());
            amc.setDescription(itemDto.getDescription());
            amc.setStartDate(itemDto.getStartDate());
            amc.setEndDate(itemDto.getEndDate());
            amc.setOwn(itemDto.isOwn());
            
            amc.setTaxPer(Integer.parseInt( itemDto.getTaxPer()));
            amc.setTaxValue(Double.parseDouble( itemDto.getTaxValue()));
            amc.setGrandTotal(Double.parseDouble( itemDto.getGrandTotal()));
            
            PoItemAmc poItemAmc = poItemAmcRepository.findById(itemDto.getPoItemId())
                    .orElseThrow(() -> new RuntimeException("Po Item not found with id: " + itemDto.getPoItemId()));
            amc.setPoItemAmc(poItemAmc);

            Oem oem = null;
            if (itemDto.getOemId() != null) {
                oem = oemRepository.findById(itemDto.getOemId()).orElse(null);
            }

            amc.setOem(oem);

            Vendor vendor=null;
            if (itemDto.getVendorId() != null) {
                vendor = distributorRepository.findById(itemDto.getVendorId()).orElse(null);
            }

            amc.setDistributor(vendor);

            amc.setItemType(itemDto.getItemType());
            System.out.println("AMC ITEM QTY"+itemDto.getQty());
            amc.setQty(itemDto.getQty());
            amc.setUnitPrice(itemDto.getUnitPrice());
            amc.setTotalPrice(itemDto.getTotalPrice());

            amc.setAnalysisPO(analysisPo); // 🔗 link parent
            return amc;
        }).collect(Collectors.toList());

//        analysisPo.setAmcs(amcs);
        analysisPo.getAmcs().addAll(amcs);
        analysisRepo.save(analysisPo);
        System.out.println("✅ AMCs saved under AnalysisPo: " + analysisPo.getAnalysisId());
  
        
        
        

		// ✅ After saving, check completion for Product items Status Updates
		
		    // Get all po_item_ids from purchase_order
		    List<String> poItemIds = po.getProductDetails()
		                             .stream()
		                             .map(PoItem::getPoItemId)
		                             .collect(Collectors.toList());

		    // Get all po_item_ids already saved in analysis
		    List<String> analysedPoItemIds = analysisPo.getProducts()
		                                             .stream()
		                                             .map(p -> p.getPoItem().getPoItemId())
		                                             .collect(Collectors.toList());
		    
		    List<String> poAmcItemIds = po.getAmcDetails()
                    .stream()
                    .map(PoItemAmc::getPoItemId)
                    .collect(Collectors.toList());
		    
		    List<String> analysedPoAmcItemIds = analysisPo.getAmcs()
                    .stream()
                    .map(a -> a.getPoItemAmc().getPoItemId())
                    .collect(Collectors.toList());
		    boolean allProductPresent = poItemIds.stream().allMatch(analysedPoItemIds::contains);
		    boolean allAmcPresent = poAmcItemIds.stream().allMatch(analysedPoAmcItemIds::contains);

		    boolean allPresent = allProductPresent && allAmcPresent;

		    
//		    boolean allPresent = poItemIds.stream().allMatch(analysedPoItemIds::contains);
		    if(allPresent)
		    {
		    	analysisPo.setAnalysisStatus("C");
		    	po.setStatus("ALC");
		    }
		    else {
		    	analysisPo.setAnalysisStatus("S");
		    	po.setStatus("ALS");
		    	
			}
		    
		 // 🔄 Save status update
			analysisRepo.save(analysisPo);
    
    		}
    
    
    public List<Map<String, Object>> getAnalysisIdWithPoNumber() {
        List<Object[]> results = analysisPoRepository.findAnalysisIdWithPoNumber();

        List<Map<String, Object>> analysisList = new ArrayList<>();

        for (Object[] row : results) {
            Map<String, Object> map = new HashMap<>();
            map.put("analysisId", row[0]);
            map.put("poNumber", row[1]);
            analysisList.add(map);
        }

        return analysisList;
    }
    
    public List<Map<String, Object>> getAnalysisIdWithPoNumberWithCustomers() {
        List<Object[]> results = analysisPoRepository.findAnalysisIdWithPoNumberWithCustomers();

        List<Map<String, Object>> analysisList = new ArrayList<>();

        for (Object[] row : results) {
            Map<String, Object> map = new HashMap<>();
            map.put("analysisId", row[0]);
//            map.put("poNumber", row[1]);
            PurchaseOrder poNumbOrder=(PurchaseOrder) row[1];
            map.put("poNumber", poNumbOrder);
            CustomerMaster customer = (CustomerMaster) row[2];
            map.put("customer", customer);
            analysisList.add(map);
        }

        return analysisList;
    }
    
    
    
    public List<Map<String, Object>> getAnalysisIdWithPoNumberWithCustomersWithCategory(String status) {
    	
    	System.out.println("STATUSSSS"+status);
    	 List<Object[]> results =null;
    	
    	 if(status.equalsIgnoreCase("partialAnalysis"))
	     {
    		 results = analysisPoRepository.findAnalysisIdWithPoNumberWithCustomersPartialAnalysis();
	     }
	     else if(status.equalsIgnoreCase("completedAnalysis"))
	     {
	    	 results = analysisPoRepository.findAnalysisIdWithPoNumberWithCustomersCompletedAnalysis();
	     }
	     else if(status.equalsIgnoreCase("partialGenerated"))
	     {
	    	 results = analysisPoRepository.findAnalysisIdWithPoNumberWithCustomersPartialGenerated();
	     }
	     else if(status.equalsIgnoreCase("completeGenerated")) 
	     {
	    		 results = analysisPoRepository.findAnalysisIdWithPoNumberWithCustomersCompletedGenerated(); 
	     }
    	
    	
    	
//        List<Object[]> results = analysisPoRepository.findAnalysisIdWithPoNumberWithCustomers();
//        results = analysisPoRepository.findAnalysisIdWithPoNumberWithCustomers();

        List<Map<String, Object>> analysisList = new ArrayList<>();

        for (Object[] row : results) {
            Map<String, Object> map = new HashMap<>();
            map.put("analysisId", row[0]);
//            map.put("poNumber", row[1]);
            PurchaseOrder poNumbOrder=(PurchaseOrder) row[1];
            map.put("poNumber", poNumbOrder);
            CustomerMaster customer = (CustomerMaster) row[2];
            map.put("customer", customer);
            analysisList.add(map);
        }

        return analysisList;
    }
    
//    commonted on 22/10/25 at 16:14
//    public List<Map<String, Object>> getAlldetailAnalysisProduct(String analysisId) {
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
//            map.put("taxPer", row[9]);
//            map.put("taxValue", row[10]);
//            map.put("oemID", row[11]);
//            map.put("poItemId", row[12]);
//            map.put("vendorId", row[13]);
//            detailAnalysisProductList.add(map);
//        }
//
//        return detailAnalysisProductList;
//    }
    
    public List<Map<String, Object>> getAlldetailAnalysisAmc(String analysisId) {
        List<Object[]> results = analysisPoRepository.findAnalysisAmcItemDetails(analysisId);

        List<Map<String, Object>> detailAnalysisAmcList = new ArrayList<>();
      
        
        
        
        for (Object[] row : results) {
            Map<String, Object> map = new HashMap<>();
            map.put("itemId", row[0]);
            map.put("sno", row[1]);
            map.put("description", row[2]);
            map.put("startDate", row[3]);
            map.put("endDate", row[4]);
            map.put("isOwn", row[5]);
            map.put("itemType", row[6]);
            map.put("qty", row[7]);
            map.put("unitPrice", row[8]);
            map.put("totalPrice", row[9]);
            map.put("taxPer", row[10]);
            map.put("taxValue", row[11]);
            map.put("oemID", row[12]);
            map.put("poItemId", row[13]);
            map.put("vendorId", row[14]);
            detailAnalysisAmcList.add(map);
        }

        return detailAnalysisAmcList;
    }
    
    
    
//    [[[[[[[[[[[[[Nikhil new code]]]]]]]]]]]]]
    
    
    public List<Map<String, Object>> getAlldetailAnalysisProduct(String analysisId) {
        List<Object[]> results = analysisPoRepository.findAnalysisProductItemDetails(analysisId);

        List<Map<String, Object>> detailAnalysisProductList = new ArrayList<>();

        for (Object[] row : results) {
            Map<String, Object> map = new HashMap<>();
            map.put("itemId", row[0]);           // index 0
            map.put("description", row[1]);      // index 1
            map.put("itemType", row[2]);         // index 2
            map.put("modelNo", row[3]);          // index 3
            map.put("partNo", row[4]);           // index 4
            map.put("qty", row[5]);              // index 5
            map.put("sno", row[6]);              // index 6
            map.put("unitPrice", row[7]);        // index 7
            map.put("totalPrice", row[8]);       // index 8
            map.put("taxPer", row[9]);           // index 9
            map.put("taxValue", row[10]);        // index 10
            map.put("oemID", row[11]);           // index 11
            map.put("poItemId", row[12]);        // index 12
            map.put("vendorId", row[13]);        // index 13
            map.put("grandTotal", row[14]);      // index 14 - This was missing!
            map.put("genStatus", row[15]);      // index 15
            
            
            detailAnalysisProductList.add(map);
        }

        return detailAnalysisProductList;
    }

    @Autowired
    private AnalysisPoProductRepository productRepository;

//    @Autowired
//    private AnalysisPoRepository analysisPoRepository;
    
    @Transactional
    public void upsertProductAnalysis(PoAnalysisUpdatingDTO details, String poType) {

        AnalysisPo analysisPo = analysisPoRepository.findById(details.getAnalysisId())
                .orElseThrow(() -> new RuntimeException("AnalysisPo not found for ID: " + details.getAnalysisId()));

        // Get existing products for this analysis
        List<AnalysisPoProduct> existingProducts = productRepository.findByAnalysisPO_AnalysisId(details.getAnalysisId());
        
        // Track which products we've processed to avoid duplicates
        Set<String> processedProductIds = new HashSet<>();

        for (ProductLineItemBifurcationDTO dto : details.getProducts()) {
            
            // Skip if we've already processed this product in this request
            String productKey = generateProductKey(dto);
            if (processedProductIds.contains(productKey)) {
                System.out.println("Skipping duplicate product in same request: " + productKey);
                continue;
            }
            processedProductIds.add(productKey);

            AnalysisPoProduct product;

            if (dto.getId() != null && !dto.getId().isEmpty()) {
                // Update existing product - FIXED: Remove the duplicate creation
                product = productRepository.findById(dto.getId())
                        .orElseThrow(() -> new RuntimeException("Product not found for ID: " + dto.getId()));
                
                System.out.println("Updating existing product: " + dto.getId());
            } else {
                // Check if this is a duplicate of an existing product in database
                AnalysisPoProduct existingDuplicate = findExistingProductByContent(dto, existingProducts);
                if (existingDuplicate != null) {
                    System.out.println("Found duplicate in database, updating: " + existingDuplicate.getItemId());
                    product = existingDuplicate;
                } else {
                    // Create genuinely new product
                    product = new AnalysisPoProduct();
                    String lastId = productRepository.findLastAnalysisProductItemId();
                    int nextIdNum = 1;

                    if (lastId != null && lastId.matches("AP\\d+")) {
                        nextIdNum = Integer.parseInt(lastId.substring(2)) + 1;
                    }

                    product.setItemId("AP" + nextIdNum);
                    System.out.println("Creating new product: " + product.getItemId());
                }
            }

            mapDtoToEntity(dto, product);
            product.setAnalysisPO(analysisPo);

            productRepository.save(product);
        }
    }

    // Generate a unique key for each product to detect duplicates in the same request
    private String generateProductKey(ProductLineItemBifurcationDTO dto) {
        return (dto.getPartNo() != null ? dto.getPartNo() : "") + "|" + 
               (dto.getDescription() != null ? dto.getDescription() : "") + "|" + 
               (dto.getPoItemId() != null ? dto.getPoItemId() : "");
    }

    // Find existing product by content (not ID)
    private AnalysisPoProduct findExistingProductByContent(ProductLineItemBifurcationDTO dto, List<AnalysisPoProduct> existingProducts) {
        return existingProducts.stream()
                .filter(existing -> isSameProductContent(dto, existing))
                .findFirst()
                .orElse(null);
    }

    // Check if DTO and Entity have the same product content
    private boolean isSameProductContent(ProductLineItemBifurcationDTO dto, AnalysisPoProduct existing) {
        boolean partNoMatch = (dto.getPartNo() != null && dto.getPartNo().equals(existing.getPartNo())) ||
                             (dto.getPartNo() == null && existing.getPartNo() == null);
        
        boolean descriptionMatch = (dto.getDescription() != null && dto.getDescription().equals(existing.getDescription())) ||
                                  (dto.getDescription() == null && existing.getDescription() == null);
        
        boolean poItemMatch = (dto.getPoItemId() != null && existing.getPoItem() != null && 
                              dto.getPoItemId().equals(existing.getPoItem().getPoItemId())) ||
                             (dto.getPoItemId() == null && (existing.getPoItem() == null || existing.getPoItem().getPoItemId() == null));

        return partNoMatch && descriptionMatch && poItemMatch;
    }

    private void mapDtoToEntity(ProductLineItemBifurcationDTO dto, AnalysisPoProduct entity) {
        // Your existing mapping code remains the same
        if (dto.getPoItemId() != null) {
            PoItem poItem = new PoItem();
            poItem.setPoItemId(dto.getPoItemId());
            entity.setPoItem(poItem);
        }

        entity.setSno(dto.getSno());
        entity.setDescription(dto.getDescription());
        entity.setPartNo(dto.getPartNo());
        entity.setModelNo(dto.getModelNo());
        entity.setItemType(dto.getItemType());
        entity.setQty(dto.getQty());
        entity.setUnitPrice(dto.getUnitPrice());
        entity.setTotalPrice(dto.getTotalPrice());

        // Tax
        try {
            entity.setTaxPer((dto.getTaxPer() != null) ? Integer.parseInt(dto.getTaxPer()) : 0);
        } catch (NumberFormatException e) {
            entity.setTaxPer(0);
        }

        try {
            entity.setTaxValue((dto.getTaxValue() != null) ? Double.parseDouble(dto.getTaxValue()) : 0d);
        } catch (NumberFormatException e) {
            entity.setTaxValue(0d);
        }

        try {
            entity.setGrandTotal((dto.getGrandTotal() != null) ? Double.parseDouble(dto.getGrandTotal()) : 0d);
        } catch (NumberFormatException e) {
            entity.setGrandTotal(0d);
        }

        // Vendor/OEM
        if (dto.getVendorId() != null) {
            Vendor v = new Vendor();
            v.setVendorId(dto.getVendorId());
            entity.setVendor(v);
        }
        if (dto.getOemId() != null) {
            Oem o = new Oem();
            o.setOemId(dto.getOemId());
            entity.setOem(o);
        }
    }

}
