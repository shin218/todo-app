package io.github.shin218.todo_app.service;

import org.springframework.stereotype.Service;

import io.github.shin218.todo_app.repository.TodoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TodoService {

    private final TodoRepository todoRepository;
}
