package org.bukkit.event.entity;

import org.bukkit.entity.Entity;
import org.bukkit.entity.Projectile;

@Deprecated
public class EntityDamageByProjectileEvent extends EntityDamageByEntityEvent {

    private Projectile projectile;

    public EntityDamageByProjectileEvent(Entity damagee, Projectile projectile, DamageCause cause, int damage) {
        this(projectile.getShooter(), damagee, projectile, cause, damage);
    }

    public EntityDamageByProjectileEvent(Entity damager, Entity damagee, Projectile projectile, DamageCause cause, int damage) {
        super(damager, projectile, DamageCause.PROJECTILE, damage);
        this.projectile = projectile;
    }

    public Projectile getProjectile() {
        return projectile;
    }

    public void setBounce(boolean bounce) {
        projectile.setBounce(bounce);
    }

    public boolean getBounce() {
        return projectile.doesBounce();
    }
}
