package com.example.userserver;

import com.example.userserver.model.Dto.CreateUserDto;
import com.example.userserver.model.Dto.FilterDto;
import com.example.userserver.model.Dto.UpdateUserDto;
import com.example.userserver.model.Dto.UserResponse;
import org.springframework.data.domain.Page;

public interface UserService {
    Page<UserResponse> filter(FilterDto fileResponse, int page, int size);
    Page<UserResponse> findAll(int page, int size);
    UserResponse findById(String id);
    UserResponse save(CreateUserDto userDto);
    UserResponse update(String id, UpdateUserDto userDto);
    void deleteById(String id);
}
