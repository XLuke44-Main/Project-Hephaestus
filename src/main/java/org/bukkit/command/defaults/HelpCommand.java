package org.bukkit.command.defaults;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.PluginCommand;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class HelpCommand extends VanillaCommand {
    private static final HelpCommand HELP_COMMAND = new HelpCommand();
    private static final Comparator<Command> COMMAND_LABEL_COMPARATOR = new Comparator<Command>() {
        public int compare(Command first, Command second) {
            return first.getLabel().compareToIgnoreCase(second.getLabel());
        }
    };

    public HelpCommand() {
        super("help");
        this.description = "Shows the help menu";
        this.usageMessage = "/help";
        this.setPermission("bukkit.command.help");
    }

    @Override
    public boolean execute(CommandSender sender, String currentAlias, String[] args) {
        sendHelp(sender);
        return true;
    }

    public static void sendHelp(CommandSender sender) {
        if (!HELP_COMMAND.testPermission(sender)) return;

        Collection<Command> commands = Bukkit.getServer().getCommandMap().getCommands();
        List<Command> available = new ArrayList<Command>(commands.size());
        for (Command command : commands) {
            if (command.isHidden() || !command.testPermissionSilent(sender)) {
                continue;
            }

            if (command instanceof PluginCommand && !((PluginCommand) command).getPlugin().isEnabled()) {
                continue;
            }

            available.add(command);
        }

        Collections.sort(available, COMMAND_LABEL_COMPARATOR);

        for (Command command : available) {
            String usage = command.getHelpUsage(sender);
            if (usage == null || usage.trim().length() == 0) {
                usage = "/" + command.getLabel();
            }

            String description = command.getDescription();
            boolean hasDescription = description != null && description.trim().length() > 0;
            int usageLength = usage.length();
            while (usageLength > 0 && usage.charAt(usageLength - 1) == '\n') {
                usageLength--;
            }

            int lineStart = 0;
            boolean firstLine = true;
            while (lineStart < usageLength) {
                int lineEnd = usage.indexOf('\n', lineStart);
                if (lineEnd < 0 || lineEnd > usageLength) {
                    lineEnd = usageLength;
                }

                String usageLine = usage.substring(lineStart, lineEnd);
                if (firstLine && hasDescription) {
                    sender.sendMessage(ChatColor.GREEN + usageLine + ChatColor.WHITE + " - " + description);
                } else {
                    sender.sendMessage(ChatColor.GREEN + usageLine);
                }

                firstLine = false;
                lineStart = lineEnd + 1;
            }
        }
    }

    @Override
    public boolean matches(String input) {
        return input.startsWith("help") || input.startsWith("?");
    }
}
