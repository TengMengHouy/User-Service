package com.example.userserver;

import com.example.userserver.model.Dto.CreateUserDto;
import com.example.userserver.model.Dto.UpdateUserDto;
import com.example.userserver.model.Dto.UserResponse;
import com.example.userserver.model.Users;

import java.util.List;

public interface UserService {
    List<UserResponse>  findAll();
    UserResponse findById(String id);
    UserResponse save(CreateUserDto userDto);
    UserResponse update(String id, UpdateUserDto userDto);
    void deleteById(String id);
}
