package org.bukkit.event.player;

import projecthephaestus.johnymuffin.LoginProcessHandler;
import org.bukkit.event.Event;

import java.net.InetAddress;

public class PlayerConnectionInitializationEvent extends Event {
    private String username;
    private InetAddress ipAddress;
    private LoginProcessHandler loginProcessHandler;
    private boolean connecting = true;

    public PlayerConnectionInitializationEvent(String username, InetAddress ipAddress, LoginProcessHandler loginProcessHandler) {
        super(Type.Player_Connection_Initialization);
        this.username = username;
        this.ipAddress = ipAddress;
        this.loginProcessHandler = loginProcessHandler;
    }

    public void disconnectPlayer(String kickReason) {
        loginProcessHandler.cancelLoginProcess(kickReason);
    }

    public String getName() {
        return username;
    }

    public InetAddress getAddress() {
        return ipAddress;
    }

}
