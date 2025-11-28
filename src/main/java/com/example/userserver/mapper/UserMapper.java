package com.example.userserver.mapper;

import com.example.userserver.model.Dto.CreateUserDto;
import com.example.userserver.model.Dto.UserResponse;
import com.example.userserver.model.Users;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponse toUserResponse(Users user);
    Users toUserByCreateUserDto(CreateUserDto userDto);
}
