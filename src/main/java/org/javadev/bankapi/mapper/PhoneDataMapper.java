package org.javadev.bankapi.mapper;

import org.javadev.bankapi.dto.PhoneDataDTO;
import org.javadev.bankapi.entity.PhoneData;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PhoneDataMapper extends Mappable<PhoneData, PhoneDataDTO> {

    @Mapping(source = "user.id", target = "userId")
    @Override
    PhoneDataDTO toDTO(PhoneData phoneData);

    @Mapping(source = "userId", target = "user.id")
    @Override
    PhoneData toEntity(PhoneDataDTO phoneDataDTO);

}