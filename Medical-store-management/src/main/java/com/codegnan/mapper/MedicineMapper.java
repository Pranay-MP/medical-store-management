package com.codegnan.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.codegnan.dto.MedicineDto;
import com.codegnan.entity.Medicine;

@Mapper(componentModel = "spring")
public interface MedicineMapper {	

    @Mapping(target = "m_name", source = "name")
    @Mapping(target = "m_company", source = "company")
    @Mapping(target = "m_price", source = "price")
    @Mapping(target = "m_expiryDate", source = "expiryDate")
    MedicineDto toDto(Medicine medicine);

    @Mapping(target = "name", source = "m_name")
    @Mapping(target = "company", source = "m_company")
    @Mapping(target = "price", source = "m_price")
    @Mapping(target = "expiryDate", source = "m_expiryDate")
    Medicine toEntity(MedicineDto medicineDto);
}

