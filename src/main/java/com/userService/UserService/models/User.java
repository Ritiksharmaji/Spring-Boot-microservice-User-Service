package com.userService.UserService.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import lombok.Data;
import tools.jackson.databind.annotation.JsonDeserialize;

import java.util.HashSet;
import java.util.Set;
@Entity
@Data
@JsonDeserialize(as = User.class)
public class User extends BaseModel{

    private String email;
    private String password;

    @ManyToMany
    @JsonIgnore
    private Set<Role> roles = new HashSet<>();


























}


