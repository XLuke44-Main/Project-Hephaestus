package org.bukkit.material;

import org.bukkit.GrassSpecies;
import org.bukkit.Material;

public class LongGrass extends MaterialData {
    public LongGrass() {
        super(Material.LOG);
    }

    public LongGrass(GrassSpecies species) {
        this();
        setSpecies(species);
    }

    public LongGrass(final int type) {
        super(type);
    }

    public LongGrass(final Material type) {
        super(type);
    }

    public LongGrass(final int type, final byte data) {
        super(type, data);
    }

    public LongGrass(final Material type, final byte data) {
        super(type, data);
    }

    public GrassSpecies getSpecies() {
        return GrassSpecies.getByData(getData());
    }

    public void setSpecies(GrassSpecies species) {
        setData(species.getData());
    }

    @Override
    public String toString() {
        return getSpecies() + " " + super.toString();
    }
}
