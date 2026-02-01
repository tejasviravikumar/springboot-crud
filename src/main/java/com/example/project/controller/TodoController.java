package com.example.project.controller;

import com.example.project.models.Todo;
import com.example.project.service.TodoService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Page;
import java.util.List;

import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.extern.slf4j.Slf4j;

@RestController // a Spring annotation that helps you implement REST APIs.
@RequestMapping("/todo") // The common endpoint
@Slf4j  // It is a facade library which uses interface and it is used for logging
public class TodoController {
    @Autowired //  Dependency Injection Inject (provide) an object of this type automatically.
    // It removes:
    //     new keyword
    //     manual object creation
    //     tight coupling
    // It removes:
    //     new keyword
    //     manual object creation
    //     tight coupling

//     Without @Autowired ❌
// TodoService todoService = new TodoService();

//     private TodoService todoService;

//     With @Autowired ✅
// @Autowired
// private TodoService todoService;

// Types of Dependency Injection
// Field Injection
// Constructor Injection
// Setter Injection
    

    private TodoService todoService;

    // Path variable
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200" , description = "Todo retrieved successfully" ),
            @ApiResponse(responseCode = "404" , description = "Todo was not found!")
    })

    @GetMapping("/{id}")
    ResponseEntity<Todo> getId(@PathVariable long id){
        try {
            Todo usertodo = todoService.getTodoById(id);
            return ResponseEntity.ok(usertodo);
        } catch (RuntimeException exception) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
}

    @GetMapping("/all")
    ResponseEntity<List<Todo>> getallwork(){
        return new ResponseEntity<List<Todo>>(todoService.getTodos(),HttpStatus.OK);
    }

    @PostMapping("/create")
    ResponseEntity<Todo> postId(@RequestBody Todo todo){
        return new ResponseEntity<>(todoService.createTodo(todo), HttpStatus.CREATED);
    }

    @PutMapping("/update")
    ResponseEntity<Todo> putToDoById(@RequestBody Todo todo){
        return new ResponseEntity<>(todoService.update(todo),HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteToDoById(@PathVariable long id){
        todoService.deleteById(id);
    }

    @DeleteMapping("delete")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deletetodo(@RequestBody Todo todo){
        todoService.deleteTodo(todo);
    }

    @GetMapping("/pagination")
    ResponseEntity<Page<Todo>> getTodosPaged(@RequestParam int page, int size){
        return new ResponseEntity<>(todoService.getAllTodoPages(page, size),HttpStatus.OK);
    }
}
