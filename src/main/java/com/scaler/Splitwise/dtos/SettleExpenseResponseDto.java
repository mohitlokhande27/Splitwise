package com.scaler.Splitwise.dtos;

import com.scaler.Splitwise.models.Transaction;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SettleExpenseResponseDto {
    private List<Transaction> suggestedTransactions;
    private ResponseStatus responseStatus;
    private String failureMessage;
}
