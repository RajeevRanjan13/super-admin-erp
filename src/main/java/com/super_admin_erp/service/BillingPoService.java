package com.super_admin_erp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.super_admin_erp.model.BillingPo;
import com.super_admin_erp.model.Oem;
import com.super_admin_erp.repository.BillingPoRepository;

import jakarta.transaction.Transactional;

@Service
public class BillingPoService {

	@Autowired
    private BillingPoRepository billingPoRepository;

    public List<BillingPo> getBillingPoDataByPoNumber(String poNumber) {
        return billingPoRepository.findByPoNumber(poNumber);
    }
    
    
    @Transactional
	public void deleteInvoiceBill(String voucherNo) {
	    BillingPo existing = billingPoRepository.findById(voucherNo)
	            .orElseThrow(() -> new RuntimeException("Invoice Bill  not found with invoice no: " + voucherNo));
	    billingPoRepository.delete(existing);
	}
    
    public BillingPo getBillingDetailsByVoucher(String voucherNo) {
        return billingPoRepository.findByVoucherNo(voucherNo);
    }
}
