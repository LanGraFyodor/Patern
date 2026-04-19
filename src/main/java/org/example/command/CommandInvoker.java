package org.example.command;

public class CommandInvoker {
    public <T> T run(Command<T> command) {
        return command.execute();
    }
}
