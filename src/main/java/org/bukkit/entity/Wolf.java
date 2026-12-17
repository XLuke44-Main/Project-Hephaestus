package org.bukkit.entity;

public interface Wolf extends Animals, Tameable {

    public boolean isAngry();

    public void setAngry(boolean angry);

    public boolean isSitting();

    public void setSitting(boolean sitting);

}
