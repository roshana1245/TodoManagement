package com.awesomecorp.todo.todomanager.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name="APP_USERS")
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private long id;
    private String firstname;
    private String lastname;

    @Column(unique=true)
    private String email;
    private String password;
    @Enumerated(EnumType.STRING)
    private UserStatus status;

    @OneToMany(cascade={ CascadeType.MERGE,  CascadeType.PERSIST}, fetch=FetchType.EAGER)
    @JoinColumn(name= "user_id")
    private List<Todo> todos;

    @OneToOne(cascade = CascadeType.ALL, fetch= FetchType.EAGER)
    private UserIdentity userIdentity;


}
