package org.bukkit.permissions;

import org.bukkit.plugin.Plugin;

import java.util.Map;
import java.util.TreeMap;

public class PermissionAttachment {
    private PermissionRemovedExecutor removed;
    private final TreeMap<String, Boolean> permissions = new TreeMap<String, Boolean>();
    private final Permissible permissible;
    private final Plugin plugin;

    public PermissionAttachment(Plugin plugin, Permissible Permissible) {
        if (plugin == null) {
            throw new IllegalArgumentException("Plugin cannot be null");
        } else if (!plugin.isEnabled()) {
            throw new IllegalArgumentException("Plugin " + plugin.getDescription().getFullName() + " is disabled");
        }

        this.permissible = Permissible;
        this.plugin = plugin;
    }

    public Plugin getPlugin() {
        return plugin;
    }

    public void setRemovalCallback(PermissionRemovedExecutor ex) {
        removed = ex;
    }

    public PermissionRemovedExecutor getRemovalCallback() {
        return removed;
    }

    public Permissible getPermissible() {
        return permissible;
    }

    public Map<String, Boolean> getPermissions() {
        return (Map<String, Boolean>)permissions.clone();
    }

    public void setPermission(String name, boolean value) {
        permissions.put(name.toLowerCase(), value);
        permissible.recalculatePermissions();
    }

    public void setPermission(Permission perm, boolean value) {
        setPermission(perm.getName(), value);
        permissible.recalculatePermissions();
    }

    public void unsetPermission(String name) {
        permissions.remove(name.toLowerCase());
        permissible.recalculatePermissions();
    }

    public void unsetPermission(Permission perm) {
        unsetPermission(perm.getName());
        permissible.recalculatePermissions();
    }

    public boolean remove() {
        try {
            permissible.removeAttachment(this);
            return true;
        } catch (IllegalArgumentException ex) {
            return false;
        }
    }
}
