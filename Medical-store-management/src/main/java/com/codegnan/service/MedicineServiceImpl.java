package com.codegnan.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.codegnan.dto.MedicineDto;
import com.codegnan.entity.Medicine;
import com.codegnan.exceptions.RecordAlreadyExistsException;
import com.codegnan.exceptions.MedicineNotFoundException;
import com.codegnan.mapper.MedicineMapper;
import com.codegnan.repository.MedicineRepository;

@Service
public class MedicineServiceImpl implements MedicineService {

	private static final Logger log = LoggerFactory.getLogger(MedicineServiceImpl.class);

	private final MedicineRepository medicineRepository;
	private final MedicineMapper medicineMapper;

	public MedicineServiceImpl(MedicineRepository medicineRepository, MedicineMapper medicineMapper) {

		this.medicineRepository = medicineRepository;
		this.medicineMapper = medicineMapper;
	}

	/*
	 * ============================ CREATE ============================
	 */

	@Override
	public MedicineDto addMedicine(MedicineDto medicineDto) {

		log.info("Saving medicine with name {}", medicineDto.getM_name());

		Optional<Medicine> existingMedicine = medicineRepository.findByName(medicineDto.getM_name());

		if (existingMedicine.isPresent()) {
			throw new RecordAlreadyExistsException("Medicine already exists with name: " + medicineDto.getM_name());
		}

		Medicine medicine = medicineMapper.toEntity(medicineDto);
		Medicine savedMedicine = medicineRepository.save(medicine);

		return medicineMapper.toDto(savedMedicine);
	}

	/*
	 * ============================ READ ============================
	 */

	@Override
	public MedicineDto getMedicineById(Long id) {

		log.info("Fetching medicine by id {}", id);

		Medicine medicine = medicineRepository.findById(id)
				.orElseThrow(() -> new MedicineNotFoundException("Medicine not found with id " + id));

		return medicineMapper.toDto(medicine);
	}

	@Override
	public List<MedicineDto> getAllMedicine() {

		log.info("Fetching all medicines");

		return medicineRepository.findAll().stream().map(medicineMapper::toDto).collect(Collectors.toList());
	}

	/*
	 * ============================ UPDATE ============================
	 */

	@Override
	public MedicineDto updateMedicine(Long id, MedicineDto medicineDto) {

		log.info("Updating medicine with id {}", id);

		Medicine existingMedicine = medicineRepository.findById(id)
				.orElseThrow(() -> new MedicineNotFoundException("Medicine not found with id " + id));

		existingMedicine.setName(medicineDto.getM_name());
		existingMedicine.setCompany(medicineDto.getM_company());
		existingMedicine.setPrice(medicineDto.getM_price());
		existingMedicine.setExpiryDate(medicineDto.getM_expiryDate());

		Medicine updatedMedicine = medicineRepository.save(existingMedicine);

		return medicineMapper.toDto(updatedMedicine);
	}

	/*
	 * ============================ DELETE ============================
	 */

	@Override
	public void deleteById(Long id) {

		log.warn("Deleting medicine with id {}", id);

		Medicine existingMedicine = medicineRepository.findById(id)
				.orElseThrow(() -> new MedicineNotFoundException("Medicine not found with id " + id));

		medicineRepository.delete(existingMedicine);
	}

}
