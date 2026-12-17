package org.bukkit;

import java.util.HashMap;
import java.util.Map;

public enum GrassSpecies {

    DEAD((byte) 0x0),

    NORMAL((byte) 0x1),

    FERN_LIKE((byte) 0x2);

    private final byte data;
    private final static Map<Byte, GrassSpecies> species = new HashMap<Byte, GrassSpecies>();

    private GrassSpecies(final byte data) {
        this.data = data;
    }

    public byte getData() {
        return data;
    }

    public static GrassSpecies getByData(final byte data) {
        return species.get(data);
    }

    static {
        for (GrassSpecies s : GrassSpecies.values()) {
            species.put(s.getData(), s);
        }
    }
}
