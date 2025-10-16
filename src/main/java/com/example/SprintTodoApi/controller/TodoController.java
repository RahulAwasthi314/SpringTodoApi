package com.example.SprintTodoApi.controller;

import org.springframework.web.bind.annotation.*;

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

    @PutMapping("{id}")
    public String updateTodo(@PathVariable String id, @RequestBody String newTodo) {
        return "updatedTodo of Id: " + id + " newTodo: " + newTodo;
    }

    @PostMapping
    public String createTodo(@RequestBody String todo) {
        return "createTodo: " + todo;
    }

    @DeleteMapping("{id}")
    public String deleteTodo(@PathVariable String id) {
        return "deletedTodo: " + id;
    }
}
