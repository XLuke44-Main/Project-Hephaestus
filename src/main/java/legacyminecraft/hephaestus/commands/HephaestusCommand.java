package legacyminecraft.hephaestus.commands;

import legacyminecraft.hephaestus.Hephaestus;
import projecthephaestus.api.HephaestusUUID;
import projecthephaestus.api.UUIDType;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;

import java.util.Arrays;
import java.util.UUID;

public class HephaestusCommand extends Command {
    public HephaestusCommand(String name) {
        super(name);
        this.description = "Show Project Hephaestus version and local player UUID information";
        this.usageMessage = "/hephaestus";
        this.setAliases(Arrays.asList("projecthephaestus"));
    }

    @Override
    public boolean execute(CommandSender sender, String currentAlias, String[] args) {
        if (args.length == 0) {
            sender.sendMessage(ChatColor.GRAY + "This server is running " + ChatColor.AQUA + "Project Hephaestus " + ChatColor.YELLOW + "1.0.0");
            sender.sendMessage(ChatColor.GRAY + "Authentication: " + ChatColor.GREEN + "local offline UUIDs only");
            return true;
        }

        if (args.length < 2 || !args[0].equalsIgnoreCase("uuid")) {
            sender.sendMessage(ChatColor.GRAY + "Usage: /hephaestus uuid <username>");
            return true;
        }

        UUID uuid = HephaestusUUID.getPlayerUUIDFromCache(args[1]);
        if (uuid == null) {
            sender.sendMessage(ChatColor.GRAY + "No cached offline UUID was found for " + ChatColor.WHITE + args[1] + ChatColor.GRAY + ".");
            return true;
        }

        sender.sendMessage(ChatColor.GRAY + "Username: " + args[1]);
        sender.sendMessage(ChatColor.GRAY + "UUID: " + uuid);
        UUIDType type = HephaestusUUID.getPlayerUUIDCacheStatus(args[1]);
        sender.sendMessage(ChatColor.GRAY + "UUID Type: " + ChatColor.RED + type.name());
        return true;
    }
}
