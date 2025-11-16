package com.scaler.Splitwise.controllers;

import com.scaler.Splitwise.dtos.ResponseStatus;
import com.scaler.Splitwise.dtos.SettleExpenseResponseDto;
import com.scaler.Splitwise.dtos.SettleGroupExpenseRequestDto;
import com.scaler.Splitwise.dtos.SettleUserExpenseRequestDto;
import com.scaler.Splitwise.services.SettleUpService;
import org.springframework.stereotype.Controller;

@Controller
public class SettleExpensesController {

    private final SettleUpService settleUpService;

    public SettleExpensesController(SettleUpService settleUpService) {
        this.settleUpService = settleUpService;
    }

    public SettleExpenseResponseDto settleGroupExpense(SettleGroupExpenseRequestDto settleGroupExpenseRequestDto) {
        SettleExpenseResponseDto settleExpenseResponseDto = new SettleExpenseResponseDto();
        settleExpenseResponseDto.setSuggestedTransactions(settleUpService.settleGroupExpense(
                settleGroupExpenseRequestDto.getGroupId()));
        settleExpenseResponseDto.setResponseStatus(ResponseStatus.SUCCESS);
        return settleExpenseResponseDto;
    }

    public SettleExpenseResponseDto settleUserExpense(SettleUserExpenseRequestDto settleUserExpenseRequestDto) {
        SettleExpenseResponseDto settleExpenseResponseDto = new SettleExpenseResponseDto();
        settleExpenseResponseDto.setSuggestedTransactions(settleUpService.settleUserExpense(
                settleUserExpenseRequestDto.getUserId()));
        settleExpenseResponseDto.setResponseStatus(ResponseStatus.SUCCESS);
        return settleExpenseResponseDto;
    }

}
