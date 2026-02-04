package com.codegnan.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class MedicineDto {

    private Long id;

    private String m_name;
    private String m_company;
    private Double m_price;
    private LocalDate m_expiryDate;
}
