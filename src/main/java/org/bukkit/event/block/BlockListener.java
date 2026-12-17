package org.bukkit.event.block;

import org.bukkit.event.Listener;

public class BlockListener implements Listener {

    public BlockListener() {}

    public void onBlockDamage(BlockDamageEvent event) {}

    public void onBlockCanBuild(BlockCanBuildEvent event) {}

    public void onBlockFromTo(BlockFromToEvent event) {}

    public void onBlockIgnite(BlockIgniteEvent event) {}

    public void onBlockPhysics(BlockPhysicsEvent event) {}

    public void onBlockPlace(BlockPlaceEvent event) {}

    public void onBlockRedstoneChange(BlockRedstoneEvent event) {}

    public void onLeavesDecay(LeavesDecayEvent event) {}

    public void onSignChange(SignChangeEvent event) {}

    public void onBlockBurn(BlockBurnEvent event) {}

    public void onBlockBreak(BlockBreakEvent event) {}

    public void onBlockForm(BlockFormEvent event) {}

    public void onBlockSpread(BlockSpreadEvent event) {}

    public void onBlockFade(BlockFadeEvent event) {}

    public void onBlockDispense(BlockDispenseEvent event) {}

    public void onBlockPistonRetract(BlockPistonRetractEvent event) {}

    public void onBlockPistonExtend(BlockPistonExtendEvent event) {}
}
