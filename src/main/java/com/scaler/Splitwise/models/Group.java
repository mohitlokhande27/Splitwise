package com.scaler.Splitwise.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity(name = "groups_tbl")
public class Group extends BaseModel {
    private String name;
    private String description;

    @ManyToOne // convention class : field -> group : user
    private User createdBy;

    @ManyToMany
    private List<User> users;

    @OneToMany(mappedBy = "group") // mappedBy will always be at One side and not many side
    private List<Expense> expenses;
}
