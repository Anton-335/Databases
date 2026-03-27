package com.example.mongodb_demo.repository;

import com.example.mongodb_demo.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends MongoRepository<User, String> {


    List<User> findByName(String name);


    List<User> findByAge(Integer age);


    List<User> findByNameAndAge(String name, Integer age);
}