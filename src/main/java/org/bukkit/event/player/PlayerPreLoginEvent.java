package org.bukkit.event.player;

import projecthephaestus.johnymuffin.ConnectionPause;
import projecthephaestus.johnymuffin.LoginProcessHandler;
import org.bukkit.event.Event;
import org.bukkit.plugin.Plugin;

import java.net.InetAddress;

public class PlayerPreLoginEvent extends Event {
    private Result result;
    private String message;
    private String name;
    private InetAddress ipAddress;
    private LoginProcessHandler loginProcessHandler;  

    public PlayerPreLoginEvent(String name, InetAddress ipAddress, LoginProcessHandler loginProcessHandler) {
        super(Type.PLAYER_PRELOGIN);
        this.loginProcessHandler = loginProcessHandler;
        this.result = Result.ALLOWED;
        this.message = "";
        this.name = name;
        this.ipAddress = ipAddress;
    }

    public ConnectionPause addConnectionPause(Plugin plugin, String connectionPauseName) {
        return loginProcessHandler.addConnectionInterrupt(plugin, connectionPauseName);
    }

    public void removeConnectionPause(ConnectionPause connectionPause) {
        loginProcessHandler.removeConnectionPause(connectionPause);
    }

    public void cancelPlayerLogin(String kickMessage) {
        loginProcessHandler.cancelLoginProcess(kickMessage);
    }

    public boolean isPlayerConnectionPaused() {
        return loginProcessHandler.isPlayerConnectionPaused();
    }

    @Deprecated
    public LoginProcessHandler getLoginProcessHandler() {
        return loginProcessHandler;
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

    public String getName() {
        return name;
    }

    public InetAddress getAddress() {
        return ipAddress;
    }

    public enum Result {

        ALLOWED,

        KICK_FULL,

        KICK_BANNED,

        KICK_WHITELIST,

        KICK_OTHER
    }
}
