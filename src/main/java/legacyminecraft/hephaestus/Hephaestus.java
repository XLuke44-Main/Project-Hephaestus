package legacyminecraft.hephaestus;

import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.CraftServer;

import java.util.LinkedList;

public final class Hephaestus {
    private static HephaestusServer server;

    private Hephaestus() {
    }

    public static LinkedList<Double> getTpsRecords() {
        return ((CraftServer) Bukkit.getServer()).getServer().getTpsRecords();
    }

    public static HephaestusServer getServer() {
        return server;
    }

    public static void setServer(HephaestusServer instance) {
        if (server != null) {
            throw new UnsupportedOperationException("Cannot redefine singleton server");
        }
        server = instance;
    }
}
