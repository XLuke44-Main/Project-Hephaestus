package org.bukkit.event.block;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.event.Cancellable;

public class BlockPhysicsEvent extends BlockEvent implements Cancellable {
    private final int changed;
    private boolean cancel = false;

    public BlockPhysicsEvent(final Block block, final int changed) {
        super(Type.BLOCK_PHYSICS, block);
        this.changed = changed;
    }

    public int getChangedTypeId() {
        return changed;
    }

    public Material getChangedType() {
        return Material.getMaterial(changed);
    }

    public boolean isCancelled() {
        return cancel;
    }

    public void setCancelled(boolean cancel) {
        this.cancel = cancel;
    }
}
