package com.super_admin_erp.dto;

import java.sql.Date;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BillingPoRequestDTO {

    // Main BillingPo fields
    private String voucherNumber;
    private String poNumber;
    private Date paymentDate;
//    private String customerName;
    private String customerId;
    private Double grossTotal;
    private Double balanceAmount;
    
    private String particulars;
    
    private String address;
    
    private Date invoiceDate;
    
 
   
    
//    private Double totalInclusiveTaxValue;
    private Double totalTaxableValue;
    private Double totalTaxes;
    private Double totAmtWithTaxes;
    private Double totalIgstValue;
    private Double totalCgstValue;
    private Double totalSgstValue;
    
    
    
    
    

    // List of BillingPoItems
    private List<BillingPoItemDTO> items;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BillingPoItemDTO {
//        private Double taxPer;
        private Double rate;
    	private Double taxableValue;
        private Double igst;
        private Double cgst;
        private Double sgst;
        private Double totalTax;
        private Double totalTaxAndAmount;
        private String taxType;   // IGST or CGST_SGST
        private String taxMode;   // INCLUSIVE or EXCLUSIVE
    }
}