package io.github.shin218.todo_app.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.shin218.todo_app.domain.Todo;
import io.github.shin218.todo_app.service.TodoService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;


@RestController
@RequestMapping("/todos")
@RequiredArgsConstructor
public class TodoController {

    private final TodoService todoService;

    // Todo 단건 조회(id별)
    @GetMapping("/{id}")
    public Todo selectById(@PathVariable("id") Long id) {
        return todoService.selectById(id);
    }

    // Todo 전체 조회(전체 list)
    @GetMapping
    public List<Todo> selectAll() {
        return todoService.selectAll();
    }

    // Todo 생성
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Todo create(@RequestBody Map<String, String> body) {
        String content = body.get("content");
        return todoService.create(content);
    }

    // Todo 수정
    @PutMapping("/{id}/content")
    public Todo updateContent(@PathVariable("id") Long id, @RequestBody Map<String, String> body) {
        String content = body.get("content");
        return todoService.updateContent(id, content);
    }

    // Todo 완료/미완료 flag
    @PutMapping("/{id}/toggle")
    public Todo toggleCompleted(@PathVariable("id") Long id) {
        return todoService.toggleCompleted(id);
    }

    // Todo 삭제
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable("id") Long id) {
        todoService.deleteById(id);
    }

}
