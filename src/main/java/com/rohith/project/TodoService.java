package com.rohith.project;

import com.rohith.project.models.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    @Autowired
    private TodoRepository todoRepository;

    //Create
    public Todo createTodo(Todo todo){

        return todoRepository.save(todo);
    }

    //Retreive
    public Todo getTodoById(Long id){
        return todoRepository.findById(id).orElseThrow(() -> new RuntimeException("Todo not found"));
    }

    //Retreive All
    public List<Todo> getTodos() {

        return todoRepository.findAll();
    }

    //Update
    public Todo updateTodo(Todo todo) {

        return todoRepository.save(todo);
    }

    //Delete by id
    public void deleteTodoById(Long id){

        todoRepository.delete(getTodoById(id));
    }

    //Delete
    public void deleteTodo(Todo todo){

        todoRepository.delete(todo);
    }
    }

