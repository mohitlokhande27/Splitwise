package com.scaler.Splitwise.commands;

public interface Command {
    Boolean matches(String input);
    void execute(String input);
}
