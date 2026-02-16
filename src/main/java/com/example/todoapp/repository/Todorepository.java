package com.example.todoapp.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import com.example.todoapp.model.Todomodel;

@Repository
public interface Todorepository extends MongoRepository<Todomodel, String> {

}
