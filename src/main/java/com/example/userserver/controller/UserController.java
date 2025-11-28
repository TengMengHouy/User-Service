package com.example.userserver.controller;

import com.example.userserver.UserService;
import com.example.userserver.model.Dto.CreateUserDto;
import com.example.userserver.model.Dto.UpdateUserDto;
import com.example.userserver.model.Dto.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/get")
    public List<UserResponse> findAll() {
        return userService.findAll();
    }

    @PostMapping("/{id}")
    public UserResponse getUserById(@PathVariable String id){
        return userService.findById(id);
    }
    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse createUser (@RequestBody CreateUserDto userDto){
     return userService.save(userDto);
    }
    @DeleteMapping("/delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUserById(@PathVariable String id){
        userService.deleteById(id);
    }
    @PutMapping("/update/{id}")
    @ResponseStatus(HttpStatus.OK)
    public UserResponse updateUserById(@PathVariable String id, @RequestBody UpdateUserDto userDto){
        return userService.update(id,userDto);
    }
}
