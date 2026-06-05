package io.github.shin218.todo_app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

import io.github.shin218.todo_app.service.TodoService;
import lombok.RequiredArgsConstructor;


@Controller
@RequiredArgsConstructor
public class TodoController {

    private final TodoService todoService;

}
