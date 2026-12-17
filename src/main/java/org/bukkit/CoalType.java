package org.bukkit;

import java.util.HashMap;
import java.util.Map;

/* @author sunkid */
public enum CoalType {
    COAL((byte) 0x0),
    CHARCOAL((byte) 0x1);

    private final byte data;
    private final static Map<Byte, CoalType> types = new HashMap<Byte, CoalType>();

    private CoalType(byte data) {
        this.data = data;
    }

    public byte getData() {
        return data;
    }

    public static CoalType getByData(final byte data) {
        return types.get(data);
    }

    static {
        for (CoalType type : CoalType.values()) {
            types.put(type.getData(), type);
        }
    }
}
