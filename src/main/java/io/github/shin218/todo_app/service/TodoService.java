package io.github.shin218.todo_app.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import io.github.shin218.todo_app.domain.Todo;
import io.github.shin218.todo_app.repository.TodoRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TodoService {

    private final TodoRepository todoRepository;

    // Todo 단건 조회(id별)
    public Todo selectById(Long id) {

        return todoRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Todo not found: " + id));
    }

    // Todo 전체 조회(전체 list)

    // Todo 생성
    public Todo create(String content) {

        Todo todo = Todo.builder()
        .content(content)
        .build();
        todoRepository.save(todo);

        return todo;
    }

    // Todo 수정

    // Todo 완료/미완료 flag

    // Todo 삭제
}
