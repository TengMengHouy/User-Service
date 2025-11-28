package com.example.userserver.model;

import com.netflix.discovery.converters.Auto;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.FieldType;
import org.springframework.data.mongodb.core.mapping.MongoId;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
@Document("Users")
public class Users {
    @Id
    private String mongoId;
    private int id;
    private String name;
    private String username;
    private String email;
    private Address address;
    private Geo geo;
    private String phone;
    private String website;
    private Company company;
}
