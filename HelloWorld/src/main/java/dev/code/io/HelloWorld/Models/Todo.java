package dev.code.io.HelloWorld.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Todo {

    @Id
    @GeneratedValue
    private Long id;

    private String title;
    private String description;   // fixed
    private Boolean completed;    // fixed
}
