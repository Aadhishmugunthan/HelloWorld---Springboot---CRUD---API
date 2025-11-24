package dev.code.io.HelloWorld;

import dev.code.io.HelloWorld.Models.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/V1/todo")
public class TodoController {
    @Autowired
    private TodoService todoService;
    @GetMapping("/get")
    String getTodo(){
        return "Todo";
    }
    //path varible
    @GetMapping("/{id}")
    ResponseEntity<Todo> getTodoBy(@PathVariable long id){
        return new ResponseEntity<>(todoService.getTodoById(id),HttpStatus.OK) ;
    }

    //request param
    @GetMapping("/")
    String getTodoByIdParam(@RequestParam long id){
        return "Todo with id good "+ id;
    }


    @PostMapping("/create")
    ResponseEntity<Todo> CreateUser(@RequestBody Todo todo){
        try {
            Todo createdtodo = todoService.createTodo(todo);
            return new ResponseEntity<>(createdtodo, HttpStatus.CREATED);
        }catch (RuntimeException exception){
            return new ResponseEntity<>(null,HttpStatus.CREATED);
        }


    }
    @PutMapping("/{id}")
    String UpdateTodoById(@PathVariable long id){
        return "update todo with id " + id;
    }
    @DeleteMapping("/{id}")
    String DeleteTodoById(@PathVariable long id){
        return "delete todo with id " + id;
    }


}
