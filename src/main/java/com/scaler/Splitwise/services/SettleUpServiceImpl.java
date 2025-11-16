package com.scaler.Splitwise.services;

import com.scaler.Splitwise.models.Expense;
import com.scaler.Splitwise.models.Group;
import com.scaler.Splitwise.models.Transaction;
import com.scaler.Splitwise.repositories.ExpenseRepository;
import com.scaler.Splitwise.repositories.GroupRepository;
import com.scaler.Splitwise.strategies.SettleUpStrategy;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SettleUpServiceImpl implements SettleUpService{

    private final GroupRepository groupRepository;
    private final ExpenseRepository expenseRepository;
    private final SettleUpStrategy settleUpStrategy;

    public SettleUpServiceImpl(GroupRepository groupRepository,
                               ExpenseRepository expenseRepository,
                               SettleUpStrategy settleUpStrategy) {
        this.groupRepository = groupRepository;
        this.expenseRepository = expenseRepository;
        this.settleUpStrategy = settleUpStrategy;
    }

    @Override
    public List<Transaction> settleGroupExpense(Long groupId) {

//        1. validate group id
        Optional<Group> groupOptional = groupRepository.findById(groupId);
        if (groupOptional.isEmpty()) {
            throw new RuntimeException("Group not found");
        }
        Group group = groupOptional.get();
//        2. get all expenses related to group
        List<Expense> groupExpenseList = expenseRepository.findAllByGroup(group);
//        3. get list of suggested transactions using algo
        List<Transaction> transactions = settleUpStrategy.settleUp(groupExpenseList);
//        4. Return the list of transaction
        return transactions;
    }

    @Override
    public List<Transaction> settleUserExpense(Long userId) {

//         1. validate
//         2. get all expenses related to user
//         3. get list of suggested transactions using algo by passing list of expenses
//         4. Filter the list of user transaction only
//         5. return list of transaction for user only
        return List.of();
    }
}
