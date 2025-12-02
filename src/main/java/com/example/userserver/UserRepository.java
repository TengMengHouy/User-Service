package com.example.userserver;

import com.example.userserver.filter.FilterableRepository;
import com.example.userserver.model.Users;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends MongoRepository<Users,String>, FilterableRepository<Users> {

    @Query("{ 'name' : {$in : ?0 }}")
    List<Users> filterByName(String name);
}
