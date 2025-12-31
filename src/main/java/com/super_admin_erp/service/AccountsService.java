package com.super_admin_erp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.annotation.JsonCreator.Mode;
import com.super_admin_erp.dto.AccountsRequestDto;
import com.super_admin_erp.dto.InspectionRequestDto;
import com.super_admin_erp.model.Accounts;
import com.super_admin_erp.model.BillingPo;
import com.super_admin_erp.model.CustomerMaster;
import com.super_admin_erp.model.GeneratePoProduct;
import com.super_admin_erp.model.GeneratePo;
import com.super_admin_erp.model.Inspection;
import com.super_admin_erp.model.InspectionItems;
import com.super_admin_erp.model.PurchaseOrder;
import com.super_admin_erp.model.Stock;
import com.super_admin_erp.model.StockItems;
import com.super_admin_erp.repository.AccountsRepository;
import com.super_admin_erp.repository.BillingPoRepository;
import com.super_admin_erp.repository.CustomerMasterRepository;
import com.super_admin_erp.repository.PurchaseOrderRepository;

@Service
public class AccountsService {

	@Autowired
	private AccountsRepository accountsRepository;
	
	@Autowired
	private CustomerMasterRepository customerMasterRepository;
	
	@Autowired
	private PurchaseOrderRepository purchaseOrderRepository;
	
	@Autowired
	private BillingPoRepository billingPoRepository;
	
	public void save(AccountsRequestDto request) {
		 
//		if (accountsRepository.existsByVoucherNo(request.getVoucherNo())) {
//	        throw new RuntimeException("Voucher number already exists: " + request.getVoucherNo());
//	    }
        Accounts acc = new Accounts();

        String lastId = accountsRepository.findLastAccountsId();
       			    int startId  = (lastId != null) ? Integer.parseInt(lastId.substring(2)) + 1 : 1;
       			    AtomicInteger nextId = new AtomicInteger(startId);

        String newAccountId = "Ac" + nextId.getAndIncrement();
        acc.setAccountId(newAccountId);
        
        
        Optional<CustomerMaster> optionalCustomer = customerMasterRepository.findById(request.getCustomerId());
        if (optionalCustomer.isPresent()) {
            CustomerMaster customer1 = optionalCustomer.get();
            acc.setCustomerId(customer1);
        } else {
//            throw new RuntimeException("Customer not found with ID: " + dto.getCustomerId());
        	System.out.println("CUstomer ID NOT FOUND");
        }

        PurchaseOrder po_number=purchaseOrderRepository.findByPoNumber(request.getPoNumber())
               		.orElseThrow(()-> new RuntimeException("Purchase Order not found"+request.getPoNumber()));
               
             
       	    acc.setPoNumber(po_number);
//       	 BillingPo voucher_no=billingPoRepository.findById(request.getVoucherNo())
//            		.orElseThrow(()-> new RuntimeException("Billing Po Voucher not found"+request.getVoucherNo()));
//       	 acc.setInvoiceNo(voucher_no);
       	 
       	    
       	    
       	    
       	    
       	    
       	    acc.setReceivingDate(request.getReceivingDate());
       	    acc.setAmountReceived(request.getAmountReceived());
       	    acc.setBalanceAmount(request.getBalanceAmount());
       	    
       	    acc.setItTds(request.getItTds());
       	    acc.setGstTds(request.getGstTds());
       	    
       	    
       	    acc.setLateDeliveryCharges(request.getLateDeliveryCharges());
       	    acc.setOtherDeduction(request.getOtherDeduction());
       	    acc.setSecurityDeduction(request.getSecurityDeduction());
       	    acc.setSafetyDeduction(request.getSafetyDeduction());
       	    
       	    acc.setTotalDeductedAmt(request.getTotalDeductedAmt());
       	    acc.setTotalEffectivePayment(request.getTotalEffectivePayment());
//       	    =======================MODE OF PAYMENT===============================================
       	    
       	    acc.setModeOfPayment(request.getModeOfPayment());
       	    acc.setTransactionNumber(request.getTransactionNumber());
       	    acc.setTransactionDate(request.getTransactionDate());
       	    
       	 if (request.getAccountNumber() != null && !request.getAccountNumber().isEmpty()) {
       	    acc.setAccountNumber(Long.parseLong(request.getAccountNumber()));
       	} else {
       	    acc.setAccountNumber(Long.parseLong("0")); // or handle it according to your business logic
       	}
//       	    acc.setAccountNumber( Long.parseLong(request.getAccountNumber()) );
       	    
       	    acc.setReceiverBankName(request.getReceiverBankName());
       	    acc.setDepositorBankName(request.getDepositorBankName());
       	    
       	    
       	    acc.setChequeNo(request.getChequeNo());
       	    acc.setChequeDate(request.getChequeDate());
       	    acc.setIssuingBankName(request.getIssuingBankName());
       	    acc.setClearanceDate(request.getClearanceDate());
       	    
       	    acc.setAmount(request.getAmount());
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	 acc.setTotalEffectivePayment(request.getTotalEffectivePayment());
       	 acc.setAmountReceived(request.getAmountReceived());
       	 acc.setBalanceAmount(request.getBalanceAmount());
       	 
       	 acc.setModeOfPayment(request.getModeOfPayment());
       	 
       	 
//       	 acc.setNetPayable(request.getNetPayable());
       	 acc.setReceivingDate(request.getReceivingDate());
       	 
       	 acc.setOtherDeduction(request.getOtherDeduction());
       	 acc.setSecurityDeduction(request.getSecurityDeduction());
       	 acc.setSafetyDeduction(request.getSafetyDeduction());
       	 acc.setLateDeliveryCharges(request.getLateDeliveryCharges());
       	 
       	 
       	 acc.setPaymentType(request.getPaymentType());
       
        
            
        accountsRepository.save(acc);
        
   
    }
	
	
	public List<Accounts> getAccountsPoDataByPoNumber(String poNumber) {
		

		 PurchaseOrder po_number=purchaseOrderRepository.findByPoNumber(poNumber)
		        		.orElseThrow(()-> new RuntimeException("Purchase Order not found"+poNumber));
		        

        return accountsRepository.findByPoNumber(po_number);
    }
	
}
