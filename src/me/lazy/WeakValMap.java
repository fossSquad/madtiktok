package me.lazy;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

public final class WeakValMap<K, V> {
    final WeakHashMap<K, WeakReference<V>> map = new WeakHashMap<>();

    public V get(Object key) {
        WeakReference<V> reference = this.map.get(key);
        if (reference == null) {
            return null;
        }
        return reference.get();
    }

    public Set<K> keySet() {
        return this.map.keySet();
    }

    public void put(K key, V value) {
        this.map.put(key, new WeakReference<>(value));
    }

    public int size() {
        return this.map.size();
    }

    public ArrayList<V> values() {
        ArrayList<V> result = new ArrayList<>();
        Iterator<WeakReference<V>> it = this.map.values().iterator();
        while (it.hasNext()) {
            V value = it.next().get();
            if (value != null) {
                result.add(value);
            }
        }
        return result;
    }
}
