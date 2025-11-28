package com.example.userserver.service;

import com.example.userserver.UserRepository;
import com.example.userserver.UserService;
import com.example.userserver.mapper.UserMapper;
import com.example.userserver.model.Dto.CreateUserDto;
import com.example.userserver.model.Dto.UpdateUserDto;
import com.example.userserver.model.Dto.UserResponse;
import com.example.userserver.model.Users;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class UserServiceImp implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final CounterService counterService;

    @Override
    public List<UserResponse> findAll() {
        List<Users> users = userRepository.findAll();
        return users.stream().map(userMapper::toUserResponse).toList() ;
    }

    @Override
    public UserResponse findById(String id) {
        return userRepository.findById(id).map(userMapper::toUserResponse).orElse(null);
    }

    @Override
    public UserResponse save(CreateUserDto userDto) {
        Users user = userMapper.toUserByCreateUserDto(userDto);
        user.setId(counterService.getNextSequence("_id"));
        return userMapper.toUserResponse(userRepository.save(user));
    }

    @Override
    public UserResponse update(String id, UpdateUserDto userDto) {
        Users user = userRepository.findById(id).orElse(null);
        if(user != null){
            user.setName(userDto.name());
            user.setUsername(userDto.username());
            user.setEmail(userDto.email());
            return userMapper.toUserResponse(userRepository.save(user));
        }
        return null;
    }

    @Override
    public void deleteById(String id) {
        userRepository.deleteById(id);
    }

}
