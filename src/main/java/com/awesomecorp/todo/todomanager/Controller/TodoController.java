package com.awesomecorp.todo.todomanager.Controller;

import com.awesomecorp.todo.todomanager.Services.TodoService;
import com.awesomecorp.todo.todomanager.entity.Todo;
import com.awesomecorp.todo.todomanager.entity.TodoStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class TodoController {
    private final TodoService todoService;
    public TodoController(TodoService todoService){
        this.todoService = todoService;

    }
    /* rest api == resource oriented
    get
    post == create resources (Todo)
    put
    delete
     */


    @PostMapping("/api/todo")
    public Todo create(@RequestBody Todo todo){
        return todoService.createTodo(todo);
    }

    @GetMapping("/api/todo")
    public List<Todo> getAllTodo (
            @RequestParam(value="title",required = false) String title,
            @RequestParam(value="status",required = false)TodoStatus status,
            @RequestParam(value="desc",required = false) String desc){

        if (null != title) {
            return todoService.findAllByTitle(title);
        }if(null != desc && null != title) {
            return todoService. findByTitleAndDescLike(title, desc);
        }if(status != null) {
            return todoService.findAllByStatus(status);
        }
        else {

            return todoService.findAllByTitle(title);

        }
    }
    @PutMapping("/api/todo")
    public Todo updateTodo ( @RequestBody Todo todo){
        return todoService.updateTodo(todo);
    }

    @DeleteMapping("/api/todo")
    public Todo delete( @RequestBody Todo todo){
        return todoService.deleteTodo(todo);
    }
    @GetMapping("/api/todo/{id}")
    public Optional<Todo> getTodoById(@PathVariable("id") int id){
        return todoService.findById(id);
    }


}