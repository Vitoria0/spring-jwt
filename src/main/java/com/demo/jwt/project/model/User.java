package com.demo.jwt.project.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("USERS")
@Data
public class User {

    @Id
    private String username;
    private String password;
}
