package org.bukkit.entity;

import org.bukkit.material.Colorable;

/* @author Cogito */
public interface Sheep extends Animals, Colorable {

    /* @author Celtic Minstrel */
    public boolean isSheared();

    /* @author Celtic Minstrel */
    public void setSheared(boolean flag);
}
