package projecthephaestus.johnymuffin;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

public final class UUIDManager {
    private static UUIDManager singleton;
    private final JSONArray uuidEntries = new JSONArray();

    private UUIDManager() {
        File cacheFile = new File("uuidcache.json");
        if (!cacheFile.exists()) {
            saveJsonArray();
        }
        try (FileReader reader = new FileReader(cacheFile)) {
            Object parsed = new JSONParser().parse(reader);
            if (parsed instanceof JSONArray) {
                JSONArray entries = (JSONArray) parsed;
                for (Object value : entries) {
                    if (value instanceof JSONObject) {
                        JSONObject entry = (JSONObject) value;
                        Object onlineFlag = entry.get("onlineUUID");
                        if (onlineFlag == null || Boolean.FALSE.equals(onlineFlag)) {
                            uuidEntries.add(entry);
                        }
                    }
                }
            }
        } catch (IOException | ParseException | RuntimeException exception) {
            System.err.println("[Hephaestus] UUID cache could not be read; starting with an empty local cache: " + exception.getMessage());
        }
    }

    public static UUID generateOfflineUUID(String username) {
        return UUID.nameUUIDFromBytes(username.getBytes(StandardCharsets.UTF_8));
    }

    public synchronized UUID getUUIDGraceful(String username) {
        UUID cached = getUUIDFromUsername(username);
        return cached == null ? generateOfflineUUID(username) : cached;
    }

    public synchronized UUID getUUIDFromUsername(String username) {
        for (Object value : uuidEntries) {
            JSONObject entry = (JSONObject) value;
            if (username.equals(entry.get("name"))) {
                try {
                    return UUID.fromString(String.valueOf(entry.get("uuid")));
                } catch (IllegalArgumentException ignored) {
                    return null;
                }
            }
        }
        return null;
    }

    public synchronized String getUsernameFromUUID(UUID uuid) {
        String username = null;
        long newestExpiry = Long.MIN_VALUE;
        for (Object value : uuidEntries) {
            JSONObject entry = (JSONObject) value;
            if (uuid.toString().equals(String.valueOf(entry.get("uuid")))) {
                long expiry = parseLong(entry.get("expiresOn"));
                if (expiry >= newestExpiry) {
                    newestExpiry = expiry;
                    username = String.valueOf(entry.get("name"));
                }
            }
        }
        return username;
    }

    public synchronized void receivedUUID(String username, UUID uuid, Long expiry) {
        for (int i = 0; i < uuidEntries.size(); i++) {
            JSONObject entry = (JSONObject) uuidEntries.get(i);
            if (username.equals(entry.get("name"))) {
                uuidEntries.remove(i);
                i--;
            }
        }

        JSONObject entry = new JSONObject();
        entry.put("name", username);
        entry.put("uuid", uuid.toString());
        entry.put("expiresOn", expiry == null ? Long.MAX_VALUE : expiry);
        entry.put("onlineUUID", Boolean.FALSE);
        uuidEntries.add(entry);
    }

    public synchronized void saveJsonArray() {
        try (FileWriter writer = new FileWriter("uuidcache.json")) {
            writer.write(uuidEntries.toJSONString());
            writer.flush();
        } catch (IOException exception) {
            System.err.println("[Hephaestus] Unable to save the local UUID cache: " + exception.getMessage());
        }
    }

    private long parseLong(Object value) {
        try {
            return Long.parseLong(String.valueOf(value));
        } catch (NumberFormatException exception) {
            return Long.MIN_VALUE;
        }
    }

    public static synchronized UUIDManager getInstance() {
        if (singleton == null) {
            singleton = new UUIDManager();
        }
        return singleton;
    }
}
