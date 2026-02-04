package com.codegnan.service;

import java.util.List;

import com.codegnan.dto.MedicineDto;

public interface MedicineService {

    // CREATE
    MedicineDto addMedicine(MedicineDto medicineDto);

    // READ
    MedicineDto getMedicineById(Long id);

    List<MedicineDto> getAllMedicine();

    // UPDATE
    MedicineDto updateMedicine(Long id, MedicineDto medicineDto);

    // DELETE
    void deleteById(Long id);
}
