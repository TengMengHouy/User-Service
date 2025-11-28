package com.example.userserver.model.Dto;

import com.example.userserver.model.Address;
import com.example.userserver.model.Company;
import com.example.userserver.model.Geo;

public record CreateUserDto(
    String name,
    String username,
    String email,
    Address address,
    Geo geo,
    String phone,
    String website,
    Company company
) { }
