package io.github.shin218.todo_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import io.github.shin218.todo_app.domain.Todo;

public interface TodoRepository extends JpaRepository<Todo, Long> { 


}
