package com.codegnan.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.codegnan.dto.MedicineDto;
import com.codegnan.exceptions.RecordAlreadyExistsException;
import com.codegnan.service.MedicineService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/medicines")
public class MedicineController {

    private static final Logger log =
            LoggerFactory.getLogger(MedicineController.class);

    private final MedicineService medicineService;

    public MedicineController(MedicineService medicineService) {
        this.medicineService = medicineService;
    }

    /* ============================
       CREATE
       ============================ */

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a new Medicine")
    public MedicineDto createMedicine(
            @Valid @RequestBody MedicineDto medicineDto)
            throws RecordAlreadyExistsException {

        log.info("Creating medicine with name {}", medicineDto.getM_name());
        return medicineService.addMedicine(medicineDto);
    }

    /* ============================
       READ
       ============================ */

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Fetch Medicine by Id")
    public MedicineDto getMedicineById(@PathVariable Long id) {

        log.info("Fetching medicine with id {}", id);
        return medicineService.getMedicineById(id);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Fetch all Medicines")
    public List<MedicineDto> getAllMedicines() {

        log.info("Fetching all medicines");
        return medicineService.getAllMedicine();
    }

    /* ============================
       UPDATE
       ============================ */

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Update Medicine by Id")
    public MedicineDto updateMedicine(
            @PathVariable Long id,
            @Valid @RequestBody MedicineDto medicineDto) {

        log.info("Updating medicine with id {}", id);
        return medicineService.updateMedicine(id, medicineDto);
    }

    /* ============================
       DELETE
       ============================ */

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete Medicine by Id")
    public void deleteMedicine(@PathVariable Long id) {

        log.warn("Deleting medicine with id {}", id);
        medicineService.deleteById(id);
    }
}
