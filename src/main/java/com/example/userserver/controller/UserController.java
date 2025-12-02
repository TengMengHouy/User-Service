package com.example.userserver.controller;

import com.example.userserver.UserRepository;
import com.example.userserver.UserService;
import com.example.userserver.model.Dto.CreateUserDto;
import com.example.userserver.model.Dto.FilterDto;
import com.example.userserver.model.Dto.UpdateUserDto;
import com.example.userserver.model.Dto.UserResponse;
import com.example.userserver.model.Users;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final UserRepository userRepository;

    @PostMapping("/filter")
    public Page<UserResponse> findAllWithFilter(
            @RequestBody FilterDto filterDto,
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false, defaultValue = "25")  int size){
        return userService.filter(filterDto,page,size);
    }

    @GetMapping
    public Page<UserResponse> findAll(
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false, defaultValue = "25")  int size) {
        return userService.findAll(page,size);
    }
    @GetMapping("/{name}")
    public List<Users> filterByName(@PathVariable String name){
        return userRepository.filterByName(name);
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
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUserById(@PathVariable String id){
        userService.deleteById(id);
    }
    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public UserResponse updateUserById(@PathVariable String id, @RequestBody UpdateUserDto userDto){
        return userService.update(id,userDto);
    }
}
