package io.github.shin218.todo_app.service;

import java.util.List;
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
    public List<Todo> selectAll() {
        return todoRepository.findAll();
    }

    // Todo 생성
    public Todo create(String content) {
        Todo todo = Todo.builder()
            .content(content)
            .build();
        
        System.out.println("content: " + content);    
        System.out.println("todo: " + todo.toString());    
        todoRepository.save(todo);

        return todo;
    }

    // Todo 수정
    public Todo updateContent(Long id, String content) {
        Todo todo = selectById(id);           
        todo.updateContent(content);            
        return todoRepository.save(todo);     
    }

    // Todo 완료/미완료 flag
    public Todo toggleCompleted(Long id) {
        Todo todo = selectById(id);
        todo.toggleCompleted();
        return todoRepository.save(todo);
    }

    // Todo 삭제
    public void deleteById(Long id) {
        todoRepository.deleteById(id);
    }
}
