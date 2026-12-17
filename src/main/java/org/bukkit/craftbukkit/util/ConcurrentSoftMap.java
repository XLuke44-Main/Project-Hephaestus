package org.bukkit.craftbukkit.util;

import com.google.common.collect.MapMaker;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/* @author raphfrk */

@Deprecated
public class ConcurrentSoftMap<K, V> {

    private final ConcurrentHashMap<K, SoftMapReference<K, V>> map = new ConcurrentHashMap<K, SoftMapReference<K, V>>();
    private final ReferenceQueue<SoftMapReference> queue = new ReferenceQueue<SoftMapReference>();
    private final LinkedList<V> strongReferenceQueue = new LinkedList<V>();
    private final int strongReferenceSize;

    public ConcurrentSoftMap() {
        this(20);
    }

    public ConcurrentSoftMap(int size) {
        strongReferenceSize = size;
    }

    private void emptyQueue() {
        SoftMapReference ref;

        while ((ref = (SoftMapReference) queue.poll()) != null) {
            map.remove(ref.key);
        }
    }

    public void clear() {
        synchronized (strongReferenceQueue) {
            strongReferenceQueue.clear();
        }
        map.clear();
        emptyQueue();
    }

    public boolean containsKey(K key) {
        emptyQueue();
        return map.containsKey(key);
    }

    public boolean containsValue(V value) {
        emptyQueue();
        return map.containsValue(value);
    }

    public Set entrySet() {
        emptyQueue();
        throw new UnsupportedOperationException("SoftMap does not support this operation, since it creates potentially stong references");
    }

    public boolean equals(Object o) {
        emptyQueue();
        throw new UnsupportedOperationException("SoftMap doesn't support equals checks");
    }

    public V get(K key) {
        emptyQueue();
        return fastGet(key);
    }

    private V fastGet(K key) {
        SoftMapReference<K, V> ref = map.get(key);

        if (ref == null) {
            return null;
        }
        V value = ref.get();

        if (value != null) {
            synchronized (strongReferenceQueue) {
                strongReferenceQueue.addFirst(value);
                if (strongReferenceQueue.size() > strongReferenceSize) {
                    strongReferenceQueue.removeLast();
                }
            }
        }
        return value;
    }

    public int hashCode() {
        emptyQueue();
        throw new UnsupportedOperationException("SoftMap doesn't support hashCode");
    }

    public boolean isEmpty() {
        emptyQueue();
        return map.isEmpty();
    }

    public Set keySet() {
        emptyQueue();
        return map.keySet();
    }

    public V put(K key, V value) {
        emptyQueue();
        V old = fastGet(key);
        fastPut(key, value);
        return old;
    }

    private void fastPut(K key, V value) {
        map.put(key, new SoftMapReference<K, V>(key, value, queue));
        synchronized (strongReferenceQueue) {
            strongReferenceQueue.addFirst(value);
            if (strongReferenceQueue.size() > strongReferenceSize) {
                strongReferenceQueue.removeLast();
            }
        }
    }

    public V putIfAbsent(K key, V value) {
        emptyQueue();
        return fastPutIfAbsent(key, value);
    }

    private V fastPutIfAbsent(K key, V value) {
        V ret = null;

        if (map.containsKey(key)) {
            SoftMapReference<K, V> current = map.get(key);

            if (current != null) {
                ret = current.get();
            }
        }

        if (ret == null) {
            SoftMapReference<K, V> newValue = new SoftMapReference<K, V>(key, value, queue);
            boolean success = false;

            while (!success) {
                SoftMapReference<K, V> oldValue = map.putIfAbsent(key, newValue);

                if (oldValue == null) {  
                    ret = null;
                    success = true;
                } else {
                    ret = oldValue.get();
                    if (ret == null) {  
                        success = map.replace(key, oldValue, newValue);  
                    } else {  
                        success = true;
                    }
                }
            }
        }

        if (ret == null) {
            synchronized (strongReferenceQueue) {
                strongReferenceQueue.addFirst(value);
                if (strongReferenceQueue.size() > strongReferenceSize) {
                    strongReferenceQueue.removeLast();
                }
            }
        }

        return ret;
    }

    public void putAll(Map other) {
        emptyQueue();
        Iterator<K> itr = other.keySet().iterator();
        while (itr.hasNext()) {
            K key = itr.next();
            fastPut(key, (V) other.get(key));
        }
    }

    public V remove(K key) {
        emptyQueue();
        SoftMapReference<K, V> ref = map.remove(key);

        if (ref != null) {
            return ref.get();
        }
        return null;
    }

    public int size() {
        emptyQueue();
        return map.size();
    }

    public Collection values() {
        emptyQueue();
        throw new UnsupportedOperationException("SoftMap does not support this operation, since it creates potentially stong references");
    }

    private static class SoftMapReference<K, V> extends SoftReference<V> {
        K key;

        SoftMapReference(K key, V value, ReferenceQueue queue) {
            super(value, queue);
            this.key = key;
        }

        @Override
        public boolean equals(Object o) {
            if (o == null) {
                return false;
            }
            if (!(o instanceof SoftMapReference)) {
                return false;
            }
            SoftMapReference other = (SoftMapReference) o;
            return other.get() == get();
        }
    }
}
