package org.bukkit.entity;

import projecthephaestus.ConnectionType;
import net.minecraft.server.Packet;
import org.bukkit.*;
import org.bukkit.command.CommandSender;
import org.bukkit.map.MapView;

import java.net.InetSocketAddress;
import java.util.UUID;

public interface Player extends HumanEntity, CommandSender, OfflinePlayer {

    public String getDisplayName();

    public void setDisplayName(String name);

    public void setCompassTarget(Location loc);

    public UUID getUniqueId();

    @Deprecated
    public UUID getPlayerUUID();

    public Location getCompassTarget();

    public InetSocketAddress getAddress();

    public void sendRawMessage(String message);

    public void kickPlayer(String message);

    public void chat(String msg);

    public boolean performCommand(String command);

    public boolean isSneaking();

    public void setSneaking(boolean sneak);

    public void saveData();

    public void loadData();

    public void setSleepingIgnored(boolean isSleeping);

    public boolean isSleepingIgnored();

    public void playNote(Location loc, byte instrument, byte note);

    public void playNote(Location loc, Instrument instrument, Note note);

    public void playEffect(Location loc, Effect effect, int data);

    public void sendBlockChange(Location loc, Material material, byte data);

    public boolean sendChunkChange(Location loc, int sx, int sy, int sz, byte[] data);

    public void sendBlockChange(Location loc, int material, byte data);

    public void sendMap(MapView map);

    @Deprecated
    public void updateInventory();

    public void awardAchievement(Achievement achievement);

    public void incrementStatistic(Statistic statistic);

    public void incrementStatistic(Statistic statistic, int amount);

    public void incrementStatistic(Statistic statistic, Material material);

    public void incrementStatistic(Statistic statistic, Material material, int amount);

    public void setPlayerTime(long time, boolean relative);

    public long getPlayerTime();

    public long getPlayerTimeOffset();

    public boolean isPlayerTimeRelative();

    public ConnectionType getConnectionType();

    public boolean hasReceivedPacket0();

    @Deprecated
    public boolean isUsingReleaseToBeta();

    public void resetPlayerTime();

    public void hidePlayer(Player player);

    public void showPlayer(Player player);

    public boolean canSee(Player player);

    public void sendPacket(final Player player, final Packet packet);

}
