package org.bukkit.event;

import org.bukkit.entity.Projectile;

import java.io.Serializable;

public abstract class Event implements Serializable {
    private final Type type;
    private final String name;

    protected Event(final Type type) {
        exAssert(type != null, "type is null");
        exAssert(type != Type.CUSTOM_EVENT, "use Event(String) to make custom events");
        this.type = type;
        this.name = null;
    }

    protected Event(final String name) {
        exAssert(name != null, "name is null");
        this.type = Type.CUSTOM_EVENT;
        this.name = name;
    }

    public final Type getType() {
        return type;
    }

    private void exAssert(boolean b, String s) {
        if (!b) {
            throw new IllegalArgumentException(s);
        }
    }

    public final String getEventName() {
        return (type != Type.CUSTOM_EVENT) ? type.toString() : name;
    }

    public enum Priority {

        Lowest,

        Low,

        Normal,

        High,

        Highest,

        Monitor
    }

    public enum Category {

        PACKET,

        PLAYER,

        ENTITY,

        BLOCK,

        LIVING_ENTITY,

        WEATHER,

        VEHICLE,

        WORLD,

        SERVER,

        INVENTORY,

        MISCELLANEOUS;
    }

    public enum Type {

        PLAYER_RECEIVE_PACKET(Category.PACKET),

        PLAYER_SEND_PACKET(Category.PACKET),

        PACKET_RECEIVED(Category.PACKET),

        CHEST_OPENED(Category.BLOCK),

        Player_Connection_Initialization(Category.PLAYER),

        PLAYER_JOIN(Category.PLAYER),

        PLAYER_LOGIN(Category.PLAYER),

        PLAYER_PRELOGIN(Category.PLAYER),

        PLAYER_RESPAWN(Category.PLAYER),

        PLAYER_KICK(Category.PLAYER),

        PLAYER_CHAT(Category.PLAYER),

        PLAYER_COMMAND_PREPROCESS(Category.PLAYER),

        PLAYER_QUIT(Category.PLAYER),

        PLAYER_MOVE(Category.PLAYER),

        PLAYER_VELOCITY(Category.PLAYER),

        PLAYER_ANIMATION(Category.PLAYER),

        PLAYER_TOGGLE_SNEAK(Category.PLAYER),

        PLAYER_INTERACT(Category.PLAYER),

        PLAYER_INTERACT_ENTITY(Category.PLAYER),

        PLAYER_EGG_THROW(Category.PLAYER),

        PLAYER_TELEPORT(Category.PLAYER),

        PLAYER_PORTAL(Category.PLAYER),

        PLAYER_ITEM_HELD(Category.PLAYER),

        PLAYER_DROP_ITEM(Category.PLAYER),

        PLAYER_PICKUP_ITEM(Category.PLAYER),

        PLAYER_CHANGED_WORLD(Category.PLAYER),

        PLAYER_BUCKET_EMPTY(Category.PLAYER),

        PLAYER_BUCKET_FILL(Category.PLAYER),

        PLAYER_INVENTORY(Category.PLAYER),

        PLAYER_BED_ENTER(Category.PLAYER),

        PLAYER_BED_LEAVE(Category.PLAYER),

        PLAYER_FISH(Category.PLAYER),

        PLAYER_ITEM_DAMAGE(Category.PLAYER),

        BLOCK_DAMAGE(Category.BLOCK),

        BLOCK_CANBUILD(Category.BLOCK),

        BLOCK_FROMTO(Category.BLOCK),

        BLOCK_IGNITE(Category.BLOCK),

        BLOCK_PHYSICS(Category.BLOCK),

        BLOCK_PLACE(Category.BLOCK),

        BLOCK_DISPENSE(Category.BLOCK),

        BLOCK_BURN(Category.BLOCK),

        LEAVES_DECAY(Category.BLOCK),

        SIGN_CHANGE(Category.BLOCK),

        REDSTONE_CHANGE(Category.BLOCK),

        BLOCK_BREAK(Category.BLOCK),

        BLOCK_FORM(Category.BLOCK),

        BLOCK_SPREAD(Category.BLOCK),

        BLOCK_FADE(Category.BLOCK),

        BLOCK_PISTON_EXTEND(Category.BLOCK),

        BLOCK_PISTON_RETRACT(Category.BLOCK),

        INVENTORY_OPEN(Category.INVENTORY),

        INVENTORY_CLOSE(Category.INVENTORY),

        INVENTORY_CLICK(Category.INVENTORY),

        INVENTORY_CHANGE(Category.INVENTORY),

        INVENTORY_TRANSACTION(Category.INVENTORY),

        FURNACE_SMELT(Category.INVENTORY),

        FURNACE_BURN(Category.INVENTORY),

        PLUGIN_ENABLE(Category.SERVER),

        PLUGIN_DISABLE(Category.SERVER),

        SERVER_COMMAND(Category.SERVER),

        MAP_INITIALIZE(Category.SERVER),

        CHUNK_LOAD(Category.WORLD),

        CHUNK_UNLOAD(Category.WORLD),

        CHUNK_POPULATED(Category.WORLD),

        ITEM_SPAWN(Category.WORLD),

        SPAWN_CHANGE(Category.WORLD),

        WORLD_SAVE(Category.WORLD),

        WORLD_INIT(Category.WORLD),

        WORLD_LOAD(Category.WORLD),

        WORLD_UNLOAD(Category.WORLD),

        PORTAL_CREATE(Category.WORLD),

        ITEM_DESPAWN(Category.ENTITY),

        PAINTING_PLACE(Category.ENTITY),

        PAINTING_BREAK(Category.ENTITY),

        ENTITY_PORTAL_ENTER(Category.ENTITY),

        CREATURE_SPAWN(Category.LIVING_ENTITY),

        ENTITY_DAMAGE(Category.LIVING_ENTITY),

        ENTITY_DAMAGE_BY_ENTITY(Category.LIVING_ENTITY),
        ENTITY_DAMAGE_BY_BLOCK(Category.LIVING_ENTITY),

        ENTITY_DEATH(Category.LIVING_ENTITY),

        ENTITY_COMBUST(Category.LIVING_ENTITY),

        ENTITY_EXPLODE(Category.LIVING_ENTITY),

        EXPLOSION_PRIME(Category.LIVING_ENTITY),

        ENTITY_TARGET(Category.LIVING_ENTITY),

        ENTITY_INTERACT(Category.LIVING_ENTITY),

        CREEPER_POWER(Category.LIVING_ENTITY),

        PIG_ZAP(Category.LIVING_ENTITY),

        ENTITY_TAME(Category.LIVING_ENTITY),

        PROJECTILE_HIT(Category.ENTITY),

        ENTITY_REGAIN_HEALTH(Category.LIVING_ENTITY),

        LIGHTNING_STRIKE(Category.WEATHER),

        WEATHER_CHANGE(Category.WEATHER),

        THUNDER_CHANGE(Category.WEATHER),

        VEHICLE_CREATE(Category.VEHICLE),

        VEHICLE_DESTROY(Category.VEHICLE),

        VEHICLE_DAMAGE(Category.VEHICLE),

        VEHICLE_COLLISION_ENTITY(Category.VEHICLE),

        VEHICLE_COLLISION_BLOCK(Category.VEHICLE),

        VEHICLE_ENTER(Category.VEHICLE),

        VEHICLE_EXIT(Category.VEHICLE),

        VEHICLE_MOVE(Category.VEHICLE),

        VEHICLE_UPDATE(Category.VEHICLE),

        CUSTOM_EVENT(Category.MISCELLANEOUS);

        private final Category category;

        private Type(Category category) {
            this.category = category;
        }

        public static Type getTypeByName(String name) {
            for (Type type : Type.values()) {
                String typeName = type.name();
                String typeName_ = typeName.replace("_", "");
                if (name.equalsIgnoreCase(typeName))
                    return type;
                if (name.equalsIgnoreCase(typeName_))
                    return type;
            }
            return null;
        }

        public Category getCategory() {
            return category;
        }
    }

    public enum Result {

        DENY,

        DEFAULT,

        ALLOW;
    }
}
