package org.bukkit.scheduler;

import org.bukkit.plugin.Plugin;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

public interface BukkitScheduler {

    public int scheduleSyncDelayedTask(Plugin plugin, Runnable task, long delay);

    public int scheduleSyncDelayedTask(Plugin plugin, Runnable task);

    public int scheduleSyncRepeatingTask(Plugin plugin, Runnable task, long delay, long period);

    public int scheduleAsyncDelayedTask(Plugin plugin, Runnable task, long delay);

    public int scheduleAsyncDelayedTask(Plugin plugin, Runnable task);

    public int scheduleAsyncRepeatingTask(Plugin plugin, Runnable task, long delay, long period);

    public <T> Future<T> callSyncMethod(Plugin plugin, Callable<T> task);

    public void cancelTask(int taskId);

    public void cancelTasks(Plugin plugin);

    public void cancelAllTasks();

    public boolean isCurrentlyRunning(int taskId);

    public boolean isQueued(int taskId);

    public List<BukkitWorker> getActiveWorkers();

    public List<BukkitTask> getPendingTasks();

}
