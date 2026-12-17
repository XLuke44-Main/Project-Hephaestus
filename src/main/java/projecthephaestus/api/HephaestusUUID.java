package projecthephaestus.api;

import projecthephaestus.johnymuffin.UUIDManager;

import java.util.UUID;

public final class HephaestusUUID {
    private HephaestusUUID() {
    }

    public static UUID getPlayerGracefulUUID(String username) {
        return UUIDManager.getInstance().getUUIDGraceful(username);
    }

    public static UUID getPlayerUUIDFromCache(String username) {
        return UUIDManager.getInstance().getUUIDFromUsername(username);
    }

    public static UUID getPlayerOfflineUUID(String username) {
        return UUIDManager.generateOfflineUUID(username);
    }

    public static UUIDType getPlayerUUIDCacheStatus(String username) {
        return getPlayerUUIDFromCache(username) == null ? UUIDType.UNKNOWN : UUIDType.OFFLINE;
    }

    public static String getPlayerUsernameFromUUID(UUID uuid) {
        return UUIDManager.getInstance().getUsernameFromUUID(uuid);
    }
}
