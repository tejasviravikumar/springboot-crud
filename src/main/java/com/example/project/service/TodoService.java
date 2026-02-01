package com.example.project.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.PageRequest;

import java.util.List;

import com.example.project.models.Todo;
import com.example.project.repository.TodoRepository;

@Service
public class TodoService {
    @Autowired
    private TodoRepository todoRepository;

    public Todo createTodo(Todo todo){
        return todoRepository.save(todo);
    }

    public Todo getTodoById(Long id){
        return todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));
    }

    // pagination
    public Page<Todo> getAllTodoPages(int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        return todoRepository.findAll(pageable);
    }

    public List<Todo> getTodos(){
        return todoRepository.findAll();
    }

    public Todo update(Todo todo){
        return todoRepository.save(todo);
    }

    public void deleteById(Long id){
        todoRepository.deleteById(id);
    }

    public void deleteTodo(Todo todo){
        todoRepository.delete(todo);
    }
}
