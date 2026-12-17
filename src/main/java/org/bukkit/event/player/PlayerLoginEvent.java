package org.bukkit.event.player;

import net.minecraft.server.NetLoginHandler;
import org.bukkit.entity.Player;

import java.net.InetAddress;
import java.net.InetSocketAddress;

public class PlayerLoginEvent extends PlayerEvent {
    private Result result;
    private String message;
    private InetAddress playerAddress;  
    private InetAddress localAddress;

    public PlayerLoginEvent(final Player player, final NetLoginHandler netLoginHandler) {
        super(Type.PLAYER_LOGIN, player);
        this.playerAddress = ((InetSocketAddress) netLoginHandler.networkManager.getSocketAddress()).getAddress();
        this.localAddress = netLoginHandler.networkManager.socket.getLocalAddress();
        this.result = Result.ALLOWED;
        this.message = "";
    }

    public PlayerLoginEvent(final Type type, final Player player, final Result result, final String message) {
        super(type, player);
        this.result = result;
        this.message = message;
    }

    public InetAddress getAddress() {
        return playerAddress;
    }

    public InetAddress getLocalAddress() {
        return localAddress;
    }

    public Result getResult() {
        return result;
    }

    public void setResult(final Result result) {
        this.result = result;
    }

    public String getKickMessage() {
        return message;
    }

    public void setKickMessage(final String message) {
        this.message = message;
    }

    public void allow() {
        result = Result.ALLOWED;
        message = "";
    }

    public void disallow(final Result result, final String message) {
        this.result = result;
        this.message = message;
    }

    public enum Result {

        ALLOWED,

        KICK_FULL,

        KICK_BANNED,

        KICK_BANNED_IP,

        KICK_WHITELIST,

        KICK_OTHER
    }
}
