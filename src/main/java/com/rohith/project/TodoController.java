package com.rohith.project;

import com.rohith.project.models.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/todo")
public class TodoController {

    @Autowired
    private TodoService todoService;
    @GetMapping("/get")
    String getTodo(){
        return "Todo API is working!";
    }

    //Retrieve data based on id no
    @GetMapping("/{id}")
    ResponseEntity<Todo> getTodoById(@PathVariable long id) {
        try {
            Todo createdTodo = todoService.getTodoById(id);
            return new ResponseEntity<>(createdTodo, HttpStatus.CREATED);

        } catch (RuntimeException exception){
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }

    }
    //Retrieve all data
    @GetMapping("")
    ResponseEntity<List<Todo>> getTodos() {
        return new ResponseEntity<List<Todo>>(todoService.getTodos(), HttpStatus.OK);
    }

    //Create data
    @PostMapping  ("/create")
    ResponseEntity<Todo> createUser(@RequestBody Todo todo) {
            Todo createdTodo = todoService.createTodo(todo);
            return new ResponseEntity<>(createdTodo, HttpStatus.CREATED);

    }

    //Update data
   @PutMapping
    ResponseEntity<Todo> UpdateTodoById(@RequestBody Todo todo) {
        return new ResponseEntity<>(todoService.updateTodo(todo), HttpStatus.OK);
    }

    //Delete data
    @DeleteMapping("/{id}")
        void deleteTodoById(@PathVariable Long id){
            todoService.deleteTodoById(id);
        }
}
