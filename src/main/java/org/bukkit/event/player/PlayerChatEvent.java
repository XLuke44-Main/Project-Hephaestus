package org.bukkit.event.player;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class PlayerChatEvent extends PlayerEvent implements Cancellable {
    private boolean cancel = false;
    private String message;
    private String format = ChatColor.GREEN + "[" + ChatColor.DARK_GREEN + "%1$s" + ChatColor.GREEN + "] " + ChatColor.WHITE + "%2$s";
    private final Set<Player> recipients;

    public PlayerChatEvent(final Player player, final String message) {
        this(Type.PLAYER_CHAT, player, message);
    }

    protected PlayerChatEvent(final Type type, final Player player, final String message) {
        super(type, player);
        recipients = new HashSet<Player>(Arrays.asList(player.getServer().getOnlinePlayers()));
        this.message = message;
    }

    public boolean isCancelled() {
        return cancel;
    }

    public void setCancelled(boolean cancel) {
        this.cancel = cancel;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setPlayer(final Player player) {
        this.player = player;
    }

    public String getFormat() {
        return format;
    }

    public void setFormat(final String format) {

        try {
            String.format(format, player, message);
        } catch (RuntimeException ex) {
            ex.fillInStackTrace();
            throw ex;
        }

        this.format = format;
    }

    public Set<Player> getRecipients() {
        return recipients;
    }
}
