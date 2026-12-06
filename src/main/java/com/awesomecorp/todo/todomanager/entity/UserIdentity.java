package com.awesomecorp.todo.todomanager.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Data
public class UserIdentity {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    @Column(unique= true)
    private String idNumber;
    @Enumerated(EnumType.STRING)
    private IdType idtype;
    private Date expiryDate;
}
