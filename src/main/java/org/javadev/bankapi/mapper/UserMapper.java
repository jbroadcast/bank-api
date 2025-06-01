package org.javadev.bankapi.mapper;

import org.javadev.bankapi.dto.UserDTO;
import org.javadev.bankapi.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Collection;

@Mapper(componentModel = "spring", uses = {EmailDataMapper.class, PhoneDataMapper.class})
public interface UserMapper extends Mappable<User, UserDTO> {

    @Mapping(source = "account.user.id", target = "account.userId")
    @Override
    UserDTO toDTO(User user);

    @Mapping(source = "account.userId", target = "account.user.id")
    @Override
    User toEntity(UserDTO userDTO);

    @Override
    Collection<UserDTO> toDTOs(Collection<User> users);

    @Override
    Collection<User> toEntities(Collection<UserDTO> userDTOs);

}
