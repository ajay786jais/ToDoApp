package com.example.todoapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.todoapp.model.Todomodel;
import com.example.todoapp.repository.Todorepository;

import java.util.List;
import java.util.Optional;

@Service
public class Todoservice {

    @Autowired
    private Todorepository repository;

    // Create
    public Todomodel createTodo(Todomodel todo) {
        return repository.save(todo);
    }

    // Get All
    public List<Todomodel> getAllTodos() {
        return repository.findAll();
    }

    // Get By ID
    public Optional<Todomodel> getTodoById(String id) {
        return repository.findById(id);
    }

    // Update
    public Todomodel updateTodo(String id, Todomodel todoDetails) {
        Optional<Todomodel> optionalTodo = repository.findById(id);

        if (optionalTodo.isPresent()) {
            Todomodel todo = optionalTodo.get();
            todo.setTitle(todoDetails.getTitle());
            todo.setDescription(todoDetails.getDescription());
            todo.setCompleted(todoDetails.isCompleted());
            return repository.save(todo);
        }

        return null;
    }

    // Delete
    public void deleteTodo(String id) {
        repository.deleteById(id);
    }
}
