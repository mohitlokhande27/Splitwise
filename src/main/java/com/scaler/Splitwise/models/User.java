package com.scaler.Splitwise.models;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity(name = "users_tbl")
public class User extends BaseModel{
    private String name;
    private int phoneNumber;
    private String password;
}
