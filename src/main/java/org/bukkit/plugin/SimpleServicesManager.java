package org.bukkit.plugin;

import java.util.*;

/* @author sk89q */
public class SimpleServicesManager implements ServicesManager {

    private final Map<Class<?>, List<RegisteredServiceProvider<?>>> providers = new HashMap<Class<?>, List<RegisteredServiceProvider<?>>>();

    public <T> void register(Class<T> service, T provider,
            Plugin plugin, ServicePriority priority) {

        synchronized (providers) {
            List<RegisteredServiceProvider<?>> registered = providers.get(service);

            if (registered == null) {
                registered = new ArrayList<RegisteredServiceProvider<?>>();
                providers.put(service, registered);
            }

            registered.add(new RegisteredServiceProvider<T>(service, provider, priority, plugin));

            Collections.sort(registered);
        }
    }

    public void unregisterAll(Plugin plugin) {
        synchronized (providers) {
            Iterator<Map.Entry<Class<?>, List<RegisteredServiceProvider<?>>>> it = providers.entrySet().iterator();

            try {
                while (it.hasNext()) {
                    Map.Entry<Class<?>, List<RegisteredServiceProvider<?>>> entry = it.next();
                    Iterator<RegisteredServiceProvider<?>> it2 = entry.getValue().iterator();

                    try {

                        while (it2.hasNext()) {
                            if (it2.next().getPlugin() == plugin) {
                                it2.remove();
                            }
                        }
                    } catch (NoSuchElementException e) {  
                    }

                    if (entry.getValue().size() == 0) {
                        it.remove();
                    }
                }
            } catch (NoSuchElementException e) {}
        }
    }

    public void unregister(Class<?> service, Object provider) {
        synchronized (providers) {
            Iterator<Map.Entry<Class<?>, List<RegisteredServiceProvider<?>>>> it = providers.entrySet().iterator();

            try {
                while (it.hasNext()) {
                    Map.Entry<Class<?>, List<RegisteredServiceProvider<?>>> entry = it.next();

                    if (entry.getKey() != service) {
                        continue;
                    }

                    Iterator<RegisteredServiceProvider<?>> it2 = entry.getValue().iterator();

                    try {

                        while (it2.hasNext()) {
                            if (it2.next().getProvider() == provider) {
                                it2.remove();
                            }
                        }
                    } catch (NoSuchElementException e) {  
                    }

                    if (entry.getValue().size() == 0) {
                        it.remove();
                    }
                }
            } catch (NoSuchElementException e) {}
        }
    }

    public void unregister(Object provider) {
        synchronized (providers) {
            Iterator<Map.Entry<Class<?>, List<RegisteredServiceProvider<?>>>> it = providers.entrySet().iterator();

            try {
                while (it.hasNext()) {
                    Map.Entry<Class<?>, List<RegisteredServiceProvider<?>>> entry = it.next();
                    Iterator<RegisteredServiceProvider<?>> it2 = entry.getValue().iterator();

                    try {

                        while (it2.hasNext()) {
                            if (it2.next().getProvider() == provider) {
                                it2.remove();
                            }
                        }
                    } catch (NoSuchElementException e) {  
                    }

                    if (entry.getValue().size() == 0) {
                        it.remove();
                    }
                }
            } catch (NoSuchElementException e) {}
        }
    }

    @SuppressWarnings("unchecked")
    public <T> T load(Class<T> service) {
        synchronized (providers) {
            List<RegisteredServiceProvider<?>> registered = providers.get(service);

            if (registered == null) {
                return null;
            }

            return (T) registered.get(0).getProvider();
        }
    }

    @SuppressWarnings("unchecked")
    public <T> RegisteredServiceProvider<T> getRegistration(Class<T> service) {
        synchronized (providers) {
            List<RegisteredServiceProvider<?>> registered = providers.get(service);

            if (registered == null) {
                return null;
            }

            return (RegisteredServiceProvider<T>) registered.get(0);
        }
    }

    public List<RegisteredServiceProvider<?>> getRegistrations(Plugin plugin) {
        synchronized (providers) {
            List<RegisteredServiceProvider<?>> ret = new ArrayList<RegisteredServiceProvider<?>>();

            for (List<RegisteredServiceProvider<?>> registered : providers.values()) {
                for (RegisteredServiceProvider<?> provider : registered) {
                    if (provider.getPlugin() == plugin) {
                        ret.add(provider);
                    }
                }
            }

            return ret;
        }
    }

    @SuppressWarnings("unchecked")
    public <T> Collection<RegisteredServiceProvider<T>> getRegistrations(Class<T> service) {
        synchronized (providers) {
            List<RegisteredServiceProvider<?>> registered = providers.get(service);

            if (registered == null) {
                return Collections.unmodifiableList(new ArrayList<RegisteredServiceProvider<T>>());
            }

            List<RegisteredServiceProvider<T>> ret = new ArrayList<RegisteredServiceProvider<T>>();

            for (RegisteredServiceProvider<?> provider : registered) {
                ret.add((RegisteredServiceProvider<T>) provider);
            }

            return Collections.unmodifiableList(ret);
        }
    }

    public Collection<Class<?>> getKnownServices() {
        return Collections.unmodifiableSet(providers.keySet());
    }

    public <T> boolean isProvidedFor(Class<T> service) {
        return getRegistration(service) != null;
    }
}
