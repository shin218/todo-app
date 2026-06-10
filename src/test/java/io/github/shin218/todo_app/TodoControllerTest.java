package io.github.shin218.todo_app;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;

import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.shin218.todo_app.controller.TodoController;
import io.github.shin218.todo_app.domain.Todo;
import io.github.shin218.todo_app.service.TodoService;

import static org.mockito.BDDMockito.given;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDateTime;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(TodoController.class)
class TodoControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean              // ← Spring Boot 3.4+ (3.3 이하면 @MockBean)
    TodoService todoService;

    @Autowired
    ObjectMapper objectMapper;   // 객체 → JSON 문자열 변환용

    @Test
    void GET_todos_id_성공시_200과_todo를_반환한다() throws Exception {
        given(todoService.selectById(1L))
            .willReturn(new Todo(1L, "운동하기", false, LocalDateTime.now()));

        mockMvc.perform(get("/todos/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.content").value("운동하기"))
            .andExpect(jsonPath("$.completed").value(false));
    }

    @Test
    void POST_todos_성공시_201을_반환한다() throws Exception {
        String requestJson = """
                { "content": "운동하기" }
                """;
        given(todoService.create(any()))
            .willReturn(new Todo(1L, "운동하기", false, LocalDateTime.now()));

        mockMvc.perform(post("/todos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").value(1));
    }
}
