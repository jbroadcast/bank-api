package org.javadev.bankapi.mapper;

import org.javadev.bankapi.dto.EmailDataDTO;
import org.javadev.bankapi.entity.EmailData;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EmailDataMapper extends Mappable<EmailData, EmailDataDTO> {

    @Mapping(source = "user.id", target = "userId")
    @Override
    EmailDataDTO toDTO(EmailData emailData);

    @Mapping(source = "userId", target = "user.id")
    @Override
    EmailData toEntity(EmailDataDTO emailDataDTO);

}