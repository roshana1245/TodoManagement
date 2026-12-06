package com.awesomecorp.todo.todomanager.repository;

import com.awesomecorp.todo.todomanager.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User,Long> {
}
