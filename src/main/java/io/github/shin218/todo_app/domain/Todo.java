package io.github.shin218.todo_app.domain;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;


@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "todos")
public class Todo {

    @Id @GeneratedValue
    private Long id;
    private String content;
    private boolean completed;
    private LocalDateTime createdAt;

}
