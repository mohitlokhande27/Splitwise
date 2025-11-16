package com.scaler.Splitwise.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Expense extends BaseModel{
    private String description;
    private double totalAmount;

    @ManyToOne
    private User createdBy;

    @ManyToOne
    private Group group;

    @ManyToMany
    private List<User> users;

    @Enumerated(EnumType.ORDINAL)
    private ExpenseType expenseType;

    @OneToMany(mappedBy = "expense")
    private List<UserExpense> userExpenses;
}
