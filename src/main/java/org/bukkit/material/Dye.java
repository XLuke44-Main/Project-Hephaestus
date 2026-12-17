package org.bukkit.material;

import org.bukkit.DyeColor;
import org.bukkit.Material;

public class Dye extends MaterialData implements Colorable {
    public Dye() {
        super(Material.INK_SACK);
    }

    public Dye(final int type) {
        super(type);
    }

    public Dye(final Material type) {
        super(type);
    }

    public Dye(final int type, final byte data) {
        super(type, data);
    }

    public Dye(final Material type, final byte data) {
        super(type, data);
    }

    public DyeColor getColor() {
        return DyeColor.getByData((byte) (15 - getData()));
    }

    public void setColor(DyeColor color) {
        setData((byte) (15 - color.getData()));
    }

    @Override
    public String toString() {
        return getColor() + " DYE(" + getData() + ")";
    }
}
