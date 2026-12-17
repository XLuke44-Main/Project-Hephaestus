package org.bukkit.entity;

import org.bukkit.util.Vector;

/* @author sk89q */
public interface Minecart extends Vehicle {

    public void setDamage(int damage);

    public int getDamage();

    public double getMaxSpeed();

    public void setMaxSpeed(double speed);

    public boolean isSlowWhenEmpty();

    public void setSlowWhenEmpty(boolean slow);

    public Vector getFlyingVelocityMod();

    public void setFlyingVelocityMod(Vector flying);

    public Vector getDerailedVelocityMod();

    public void setDerailedVelocityMod(Vector derailed);
}
