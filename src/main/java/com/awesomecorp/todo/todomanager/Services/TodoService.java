package com.awesomecorp.todo.todomanager.Services;

import com.awesomecorp.todo.todomanager.entity.Todo;
import com.awesomecorp.todo.todomanager.entity.TodoStatus;
import com.awesomecorp.todo.todomanager.repository.Todorepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class TodoService {
    private final Todorepository todorepository;

    public TodoService(Todorepository todorepository) {
        this.todorepository = todorepository;
    }

    // service
    public Todo createTodo(Todo todo) {
        if (null == todo || todo.getTitle() == null || todo.getDescription() == null) {
            throw new RuntimeException("Todo title, description cannot be null");

        }
        todo.setStatus(TodoStatus.NEW);
        todo.setCreateAt(new Date());
        todo.setDueDate(Date.from(Instant.now().plusSeconds(350000)));
        return todorepository.save(todo);
    }

    public List<Todo> findAllTodos() {
        return todorepository.findAll();
    }

    public Todo updateTodo(Todo todo) {
        Todo fromDb = todorepository.findById(todo.getId()).orElseThrow(() -> new RuntimeException("Todo Not found"));
        if (todo.getTitle() == null || todo.getDescription() == null) {
            throw new RuntimeException("Title or description can't be null");
        }
        fromDb.setTitle(todo.getTitle());
        fromDb.setDescription(todo.getDescription());
        return todorepository.save(fromDb);
    }

    public Todo deleteTodo(Todo todo) {
        todorepository.delete(todo);
        return todo;

    }

    public Optional<Todo> findById(int id) {
        return todorepository.findById(id);
    }

    public List<Todo> findAllByTitle(String title) {
        return todorepository.findByTitle(title);
    }

    public List<Todo> findByTitleAndDescLike(String title, String description) {
        return todorepository.findAllByTitleAndDescriptionLike(title, description);
    }

    public List<Todo> findAllByStatus(TodoStatus status) {
    return todorepository.findAllByStatus(status); }
}