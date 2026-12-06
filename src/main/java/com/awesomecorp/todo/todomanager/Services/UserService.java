package com.awesomecorp.todo.todomanager.Services;


import com.awesomecorp.todo.todomanager.entity.Todo;
import com.awesomecorp.todo.todomanager.entity.User;
import com.awesomecorp.todo.todomanager.repository.UserRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {
    private final UserRepo userRepo;
    private final TodoService  todoService;

    public UserService(UserRepo userRepo, TodoService todoService) {
        this.userRepo = userRepo;
        this.todoService =todoService;
     }

    public User createUser(User user) {
        if(user.getTodos()!=null && user.getTodos().size()>0) {
            List<Todo> todos = user.getTodos().stream().map(todoService::createTodo).collect(Collectors.toList());
            user.setTodos(todos);
        }
        return userRepo.save(user);

     }
     public List<User> getAllUsers(){
         return userRepo.findAll();
     }

     public User updateUser(User user) {
        return userRepo.save(user);
     }

     public User deleteUser(User user) {
        userRepo.delete(user);
        return user;
     }
}
