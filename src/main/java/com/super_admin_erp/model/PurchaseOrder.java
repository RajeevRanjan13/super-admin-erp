package com.super_admin_erp.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
//import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.aspectj.lang.annotation.After;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Getter
@Setter
@Entity
@Table(name = "purchase_order")
public class PurchaseOrder {
   
    @Id
    @Column(name = "po_number", nullable = false, unique = true,columnDefinition = "text")
    private String poNumber;
    
    @Column(name = "po_date", nullable = false)
    private LocalDate poDate;
    @Column(name = "start_date")
    private LocalDate startDate;
    @Column(name = "end_date")
    private LocalDate endDate;
    
    @Column(name = "service_start_date")
    private LocalDate serviceStartDate;
    @Column(name = "service_end_date")
    private LocalDate serviceEndDate;
    
    @Column(name = "rfp_no", columnDefinition = "text")
    private String rfpNo;
    @Column(name = "rfp_date")
    private LocalDate rfpDate;
    @Column(name = "rfp_upload_path", columnDefinition = "TEXT")
    private String rfpUploadPath;
    @Column(name = "bid_no", columnDefinition = "text")
    private String bidNo;
    @Column(name = "bid_date")
    private LocalDate bidDate;
    @Column(name = "bid_upload_path", columnDefinition = "TEXT")
    private String bidUploadPath;
    @Column(name = "po_upload_path", columnDefinition = "TEXT")
    private String poUploadPath;
    @Column(name = "po_type", nullable = false, length = 10)
    private String poType;
    @Column(name="total",length = 12)
    private String total;
    
    @Column(name = "status",length = 10)
    private String status;
    
    @Column(name = "gen_status",length = 2)
    private String genStatus;
    
    // Relations
//    @ManyToOne(fetch = FetchType.LAZY)
    @ManyToOne
    @JoinColumn(name = "customer_id", referencedColumnName = "customer_id")
    @JsonIgnore
    private CustomerMaster customer;
    
    @ManyToOne
    @JoinColumn(name = "customer_office_id",referencedColumnName = "customer_office_id")
    private CustomerOfficeMaster customerOfficeId;
    
    @ManyToOne
    @JoinColumn(name = "nodal_id",referencedColumnName = "nodal_id")
    private NodalAgency nodalId;
    
    @Column(name = "single_multiple",length = 10)
    private String singleMultiple; // values: "YES" or "NO"

    @Column(name = "consignee_pdf_path", columnDefinition = "text")
    private String consigneePdfPath;
    
    @Column(name = "tax_type",length = 15)
    private String taxType;
    
    @Column(name = "tax_per")
    private Integer taxPer;
    
    @Column(name = "tax_value")
    private double taxValue;
    
    
    @Column(name = "tot_amt_with_tax")
    private double totAmtWithTax;
    
    @Column(name="allow_changes",length = 3)
    private String allowChanges;
    
    @OneToMany(mappedBy = "purchaseOrder", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PoItem> productDetails = new ArrayList<>();
    @OneToMany(mappedBy = "purchaseOrder", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PoItemAmc> amcDetails = new ArrayList<>(); 
    
    @OneToMany(mappedBy = "purchaseOrder", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PoJobWork> jobWorkDetails = new ArrayList<>();
    
//    @OneToOne(mappedBy = "purchaseOrder", cascade = CascadeType.ALL, orphanRemoval = true)
//    @JsonIgnore
//    private PoConsignee poConsignee;
}


