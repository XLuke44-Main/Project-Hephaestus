package org.bukkit.command;

import org.bukkit.Server;
import org.bukkit.permissions.Permissible;

public interface CommandSender extends Permissible {

    public void sendMessage(String message);

    public Server getServer();

    public String getName();
}
