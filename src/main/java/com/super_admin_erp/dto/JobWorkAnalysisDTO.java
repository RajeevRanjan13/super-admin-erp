package com.super_admin_erp.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class JobWorkAnalysisDTO {
    private int sno;                 // Selected sno from master job work list
    private String description;      // Editable description
    private LocalDate startDate;     // Tentative Start
    private LocalDate endDate;       // Tentative End (mapped to tentativeDate in Entity)
    private double estimatedCost;    // Estimated Price
}
