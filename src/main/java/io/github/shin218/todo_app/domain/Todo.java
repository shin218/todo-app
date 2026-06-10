package io.github.shin218.todo_app.domain;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;


@ToString
@Builder
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Entity
@Table(name = "todos")
public class Todo {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String content;
    private boolean completed;
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    public void updateContent(String content) {
        this.content = content;
    }

    public void toggleCompleted() {
        this.completed = !this.completed;
    }

}
