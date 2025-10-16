package com.example.SprintTodoApi.controller;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
public class TodoController {

    @GetMapping
    public String getAllProducts() {
        return "getAllTodos";
    }

    @GetMapping("{id}")
    public String getTodoById(@PathVariable String id) {
        return "getTodoById: " + id;
    }

    @PutMapping
    public String updateTodo(@PathVariable String id, @PathVariable String newTodo) {
        return "updatedTodo of Id: " + id + " newTodo: " + newTodo;
    }

    @PostMapping
    public String createTodo(@PathVariable String todo) {
        return "createTodo: " + todo;
    }

    @DeleteMapping
    public String deleteTodo(@PathVariable String id) {
        return "deletedTodo: " + id;
    }
}
