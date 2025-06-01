package org.javadev.bankapi.mapper;

import org.javadev.bankapi.dto.AccountDTO;
import org.javadev.bankapi.entity.Account;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AccountMapper extends Mappable<Account, AccountDTO> {

    @Mapping(source = "user.id", target = "userId")
    @Override
    AccountDTO toDTO(Account account);

    @Mapping(source = "userId", target = "user.id")
    @Override
    Account toEntity(AccountDTO accountDTO);

}