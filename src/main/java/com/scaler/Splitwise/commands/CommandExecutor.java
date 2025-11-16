package com.scaler.Splitwise.commands;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CommandExecutor {
    private List<Command> commands;
    private SettleUpCommand settleUpCommand;

    public CommandExecutor(SettleUpCommand settleUpCommand) {
        this.settleUpCommand = settleUpCommand;
        this.commands = new ArrayList<>();
        addToList(this.settleUpCommand);
    }

    public void addToList(Command cmd) {
        this.commands.add(cmd);
    }

    public void execute(String input) {
        for(Command command : this.commands) {
            if(command.matches(input)) {
                command.execute(input);
                break;
            }
        }
    }
}
