package com.example.todoapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.todoapp.model.Todomodel;
import com.example.todoapp.service.Todoservice;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/todos")
public class Todocontroller {

    @Autowired
    private Todoservice service;

    // Create Todo
    @PostMapping
    public Todomodel createTodo(@RequestBody Todomodel todo) {
        return service.createTodo(todo);
    }

    // Get All Todos
    @GetMapping
    public List<Todomodel> getAllTodos() {
        return service.getAllTodos();
    }

    // Get Todo By ID
    @GetMapping("/{id}")
    public Optional<Todomodel> getTodoById(@PathVariable String id) {
        return service.getTodoById(id);
    }

    // Update Todo
    @PutMapping("/{id}")
    public Todomodel updateTodo(@PathVariable String id, @RequestBody Todomodel todo) {
        return service.updateTodo(id, todo);
    }

    // Delete Todo
    @DeleteMapping("/{id}")
    public void deleteTodo(@PathVariable String id) {
        service.deleteTodo(id);
    }
}
