package com.userService.UserService.models;

import jakarta.persistence.Entity;
import lombok.Data;
import tools.jackson.databind.annotation.JsonDeserialize;

@Entity
@Data
@JsonDeserialize(as = Role.class)
public class Role extends BaseModel{
    private String role;

}
