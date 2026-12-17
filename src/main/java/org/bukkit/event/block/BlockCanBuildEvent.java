package org.bukkit.event.block;

import org.bukkit.Material;
import org.bukkit.block.Block;

public class BlockCanBuildEvent extends BlockEvent {
    protected boolean buildable;
    protected int material;

    public BlockCanBuildEvent(Block block, int id, boolean canBuild) {
        super(Type.BLOCK_CANBUILD, block);
        buildable = canBuild;
        material = id;
    }

    public boolean isBuildable() {
        return buildable;
    }

    public void setBuildable(boolean cancel) {
        this.buildable = cancel;
    }

    public Material getMaterial() {
        return Material.getMaterial(material);
    }

    public int getMaterialId() {
        return material;
    }
}
