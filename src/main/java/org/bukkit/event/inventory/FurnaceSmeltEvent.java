package org.bukkit.event.inventory;

import org.bukkit.block.Block;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.inventory.ItemStack;

public class FurnaceSmeltEvent extends Event implements Cancellable{
    private Block furnace;
    private ItemStack source;
    private ItemStack result;
    private boolean cancelled;

    public FurnaceSmeltEvent(Block furnace, ItemStack source, ItemStack result) {
        super(Type.FURNACE_SMELT);

        this.furnace = furnace;
        this.source = source;
        this.result = result;
        this.cancelled = false;
    }

    public Block getFurnace() {
        return furnace;
    }

    public ItemStack getSource() {
        return source;
    }

    public ItemStack getResult() {
        return result;
    }

    public void setResult(ItemStack result) {
         this.result = result;
    }

    public boolean isCancelled() {
        return cancelled;
    }

    public void setCancelled(boolean cancel) {
        this.cancelled = cancel;
    }
}
