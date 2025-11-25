package dev.code.io.HelloWorld.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Data
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor

public class Todo {

    @Id
    @GeneratedValue
    private Long id;

    @NotNull(message = "Title cannot be null")
    @NotBlank(message = "Title cannot be blank")
    @Size(min = 5, max = 15, message = "Title must be between 5 and 15 characters")
    private String title;

    private String description;
    private Boolean completed;

//    AllArgsConstructor
//    public Todo(Boolean completed, String description, String title, Long id) {
//        this.completed = completed;
//        this.description = description;
//        this.title = title;
//        this.id = id;
//    }
//    NoArgsConstructor
//    public Todo() {
//    }
}
