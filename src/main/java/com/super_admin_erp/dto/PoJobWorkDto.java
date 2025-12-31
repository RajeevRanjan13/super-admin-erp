package com.super_admin_erp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDate;

@Data
@AllArgsConstructor
public class PoJobWorkDto {
    private int sno;
    private String description;
    private LocalDate tentativeDate;
}