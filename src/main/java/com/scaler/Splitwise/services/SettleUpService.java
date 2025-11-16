package com.scaler.Splitwise.services;

import com.scaler.Splitwise.models.Transaction;

import java.util.List;

public interface SettleUpService {
    List<Transaction> settleGroupExpense(Long groupId);
    List<Transaction> settleUserExpense(Long userId);
}
