package com.scaler.Splitwise.repositories;

import com.scaler.Splitwise.models.Expense;
import com.scaler.Splitwise.models.Group;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    List<Expense> findAllByGroup(Group group);
}
