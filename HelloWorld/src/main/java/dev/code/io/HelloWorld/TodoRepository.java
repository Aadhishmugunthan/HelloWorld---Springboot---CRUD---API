package dev.code.io.HelloWorld;

import dev.code.io.HelloWorld.Models.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

//CRUD - Create Read update and delete
public interface TodoRepository extends JpaRepository<Todo, Long> {



}
