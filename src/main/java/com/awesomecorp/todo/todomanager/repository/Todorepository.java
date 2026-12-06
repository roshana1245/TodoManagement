package com.awesomecorp.todo.todomanager.repository;

import com.awesomecorp.todo.todomanager.entity.Todo;
import com.awesomecorp.todo.todomanager.entity.TodoStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface Todorepository extends JpaRepository<Todo, Integer> {
    List<Todo> findByTitle(String title);

    @Query(value = "SELECT * FROM MY_TODO_LIST WHERE TITLE=:title AND DESCRIPTION LIKE %:description%", nativeQuery = true)
    List<Todo> findAllByTitleAndDescriptionLike(String title, String description);

    List<Todo> findAllByStatus(TodoStatus status);
}


