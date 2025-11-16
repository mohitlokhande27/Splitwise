package com.scaler.Splitwise.strategies;

import com.scaler.Splitwise.models.Expense;
import com.scaler.Splitwise.models.Transaction;
import com.scaler.Splitwise.models.User;
import com.scaler.Splitwise.models.UserExpense;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class GeneralSettleUpStrategy implements SettleUpStrategy {

    @Override
    public List<Transaction> settleUp(List<Expense> expenses) {
        Map<User, Double> userExpenseMap = new HashMap<User, Double>();
        for(Expense expense : expenses) {
            for(UserExpense userExpense : expense.getUserExpenses()) {
                User user = userExpense.getUser();
                if(userExpenseMap.containsKey(user)) {
                    userExpenseMap.put(user, userExpenseMap.get(user) + userExpense.getAmount());
                } else {
                    userExpenseMap.put(user, userExpense.getAmount());
                }
            }
        }
        List<Transaction> transactions = new ArrayList<>();
        List<User> users = new ArrayList<>(userExpenseMap.keySet());

        // total  n-1 transactions as last user would already be settled
        for(int i=0; i<users.size()-1; i++) {
            User firstUser = users.get(i);
            User secondUser = users.get(i+1);
            Transaction transaction = new Transaction();
            if(userExpenseMap.get(firstUser) > userExpenseMap.get(secondUser)) {
                transaction.setFrom(secondUser);
                transaction.setTo(firstUser);
                transaction.setAmount(userExpenseMap.get(firstUser));
                userExpenseMap.remove(firstUser);
                userExpenseMap.put(secondUser, userExpenseMap.get(firstUser) + userExpenseMap.get(secondUser));
                transactions.add(transaction);
            } else {
                transaction.setFrom(firstUser);
                transaction.setTo(secondUser);
                transaction.setAmount(userExpenseMap.get(secondUser));
                userExpenseMap.remove(secondUser);
                userExpenseMap.put(firstUser, userExpenseMap.get(firstUser) + userExpenseMap.get(secondUser));
                transactions.add(transaction);
            }
        }
        return transactions;
    }
}
