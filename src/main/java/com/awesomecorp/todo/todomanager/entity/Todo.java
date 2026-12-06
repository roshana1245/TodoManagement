package com.awesomecorp.todo.todomanager.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Table(name= "MY_TODO_LIST")
@Data
public class Todo {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    private String title;
    private String description;
    private TodoStatus status;

    @JsonFormat(shape=JsonFormat.Shape.STRING, pattern= "yyyy-MM-dd")
    private Date createAt;

    @JsonFormat(shape=JsonFormat.Shape.STRING, pattern= "yyyy-MM-dd")
    private Date dueDate;

}
