package org.bukkit.event.server;

import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;

public class ServerCommandEvent extends ServerEvent {
    private String command;
    private CommandSender sender;
    public ServerCommandEvent(ConsoleCommandSender console, String message) {
        super(Type.SERVER_COMMAND);
        command = message;
        sender = console;
    }

    public String getCommand() {
        return command;
    }

    public void setCommand(String message) {
        this.command = message;
    }

    public CommandSender getSender() {
        return sender;
    }
}
