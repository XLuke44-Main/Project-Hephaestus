package org.bukkit;

import java.util.HashMap;
import java.util.Map;

/* @author sunkid */
public enum TreeSpecies {

    GENERIC((byte) 0x0),

    REDWOOD((byte) 0x1),

    BIRCH((byte) 0x2);

    private final byte data;
    private final static Map<Byte, TreeSpecies> species = new HashMap<Byte, TreeSpecies>();

    private TreeSpecies(final byte data) {
        this.data = data;
    }

    public byte getData() {
        return data;
    }

    public static TreeSpecies getByData(final byte data) {
        return species.get(data);
    }

    static {
        for (TreeSpecies s : TreeSpecies.values()) {
            species.put(s.getData(), s);
        }
    }
}
