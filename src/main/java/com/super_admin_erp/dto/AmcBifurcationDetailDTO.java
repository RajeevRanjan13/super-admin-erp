package com.super_admin_erp.dto;

import java.time.LocalDate;

import com.super_admin_erp.model.Vendor;
import com.super_admin_erp.model.Oem;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class AmcBifurcationDetailDTO {
	  	private int sno;
	    private String description;
	    private boolean own;
	    private String oemName;
	    private Oem oem;
	    private String oemId;
	    private String distributorName;
	    private Vendor distributor;
	    private String distributorId;
	    private String itemType;
	    private double totalPrice;
	    
	    private LocalDate startDate;    // maps to entity startDate
	    private LocalDate endDate;      // maps to entity endDate
}
