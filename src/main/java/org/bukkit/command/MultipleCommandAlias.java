package org.bukkit.command;

public class MultipleCommandAlias extends Command {
    private Command[] commands;

    public MultipleCommandAlias(String name, Command[] commands) {
        super(name);
        this.commands = commands;
    }

    @Override
    public boolean testPermissionSilent(CommandSender sender) {
        for (Command command : commands) {
            if (!command.testPermissionSilent(sender)) {
                return false;
            }
        }
        return commands.length > 0;
    }

    @Override
    public boolean execute(CommandSender sender, String commandLabel, String[] args) {
        boolean result = false;

        for (Command command : commands) {
            result |= command.execute(sender, commandLabel, args);
        }

        return result;
    }
}
