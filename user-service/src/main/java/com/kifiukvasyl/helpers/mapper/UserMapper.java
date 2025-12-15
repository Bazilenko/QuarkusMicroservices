package com.kifiukvasyl.helpers.mapper;

import com.kifiukvasyl.BLL.DTOs.UserConciseResponse;
import com.kifiukvasyl.model.User;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.JAKARTA)
public interface UserMapper {


    UserConciseResponse toDto(User user);


    @Mapping(target = "id", ignore = true)
    User toEntity(UserConciseResponse dto);

    List<UserConciseResponse> toDtoList(List<User> users);
}
