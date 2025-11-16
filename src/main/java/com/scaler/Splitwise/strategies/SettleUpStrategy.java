package com.scaler.Splitwise.strategies;

import com.scaler.Splitwise.models.Expense;
import com.scaler.Splitwise.models.Transaction;

import java.util.List;

public interface SettleUpStrategy {
    List<Transaction> settleUp(List<Expense> expenses);
}
