package com.scaler.Splitwise.commands;

import com.scaler.Splitwise.controllers.SettleExpensesController;
import com.scaler.Splitwise.dtos.ResponseStatus;
import com.scaler.Splitwise.dtos.SettleExpenseResponseDto;
import com.scaler.Splitwise.dtos.SettleGroupExpenseRequestDto;
import com.scaler.Splitwise.models.Transaction;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class SettleUpCommand implements Command{

    private final SettleExpensesController settleExpensesController;
    public SettleUpCommand(SettleExpensesController settleExpensesController) {
        this.settleExpensesController = settleExpensesController;
    }

    //SettleUpGroup g1
    @Override
    public Boolean matches(String input) {
        List<String> tokens = Arrays.asList(input.split(" "));
        return tokens.size() != 2 && !tokens.get(0).equals(CommandRegistry.SettleUpGroup);
    }

    @Override
    public void execute(String input) {
        List<String> tokens = Arrays.asList(input.split(" "));
        SettleGroupExpenseRequestDto settleGroupExpenseRequestDto = new SettleGroupExpenseRequestDto();
        settleGroupExpenseRequestDto.setGroupId(Long.parseLong(tokens.get(1)));
        SettleExpenseResponseDto settleExpenseResponseDto = settleExpensesController
                .settleGroupExpense(settleGroupExpenseRequestDto);
        if (settleExpenseResponseDto.getResponseStatus().equals(ResponseStatus.SUCCESS)) {
            List<Transaction> transactions = settleExpenseResponseDto.getSuggestedTransactions();
            for(Transaction transaction: transactions) {
                System.out.println("User " + transaction.getFrom() + " has to pay " +
                        + transaction.getAmount() + " to User " + transaction.getTo());
            }
        }
    }
}
