package dev.code.io.HelloWorld;

import dev.code.io.HelloWorld.Models.Todo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/V1/todo")
@Slf4j
public class TodoController {

    @Autowired
    private TodoService todoService;

    @GetMapping("/{id}")
    ResponseEntity<Todo> getTodoBy(@PathVariable long id){
        try {
            Todo todo = todoService.getTodoById(id);
            return new ResponseEntity<>(todo, HttpStatus.OK);
        } catch (RuntimeException e){
            log.info("Error");
            log.warn("");
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/page")
    ResponseEntity<Page<Todo>> getTodosPaged(
            @RequestParam int page,
            @RequestParam int size){
        return new ResponseEntity<>(todoService.getAllTodosPages(page, size), HttpStatus.OK);
    }

    @PostMapping("/create")
    ResponseEntity<Todo> createTodo(@RequestBody Todo todo){
        return new ResponseEntity<>(todoService.createTodo(todo), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    ResponseEntity<Todo> updateTodo(@PathVariable long id, @RequestBody Todo todo){
        todo.setId(id); // important
        return new ResponseEntity<>(todoService.updateTodo(todo), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    void deleteTodo(@PathVariable long id){
        todoService.deleteTodoById(id);
    }

    @GetMapping
    ResponseEntity<List<Todo>> getTodos(){
        return new ResponseEntity<>(todoService.getTodos(), HttpStatus.OK);
    }
}
