package org.bukkit;

import java.util.HashMap;
import java.util.Map;

/* @author sunkid */
public enum CropState {

    SEEDED((byte) 0x0),

    GERMINATED((byte) 0x1),

    VERY_SMALL((byte) 0x2),

    SMALL((byte) 0x3),

    MEDIUM((byte) 0x4),

    TALL((byte) 0x5),

    VERY_TALL((byte) 0x6),

    RIPE((byte) 0x7);

    private final byte data;
    private final static Map<Byte, CropState> states = new HashMap<Byte, CropState>();

    private CropState(final byte data) {
        this.data = data;
    }

    public byte getData() {
        return data;
    }

    public static CropState getByData(final byte data) {
        return states.get(data);
    }

    static {
        for (CropState s : CropState.values()) {
            states.put(s.getData(), s);
        }
    }
}
