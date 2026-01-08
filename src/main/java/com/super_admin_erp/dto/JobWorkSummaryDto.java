package com.super_admin_erp.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class JobWorkSummaryDto {
	private String jobWorkId;
	
    private int sno;
    private String description;
    private LocalDate tentativeStartDate;
    private LocalDate tentativeEndDate;
    private double estimatedPrice;
    
 // 🔥 NEW (saved by engineer)
    private LocalDate completionDate;
}

