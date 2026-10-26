package me.lazy;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

public final class ViewTagMap<K, V> {
    final int id;
    final WeakHashMap<K, Boolean> keys = new WeakHashMap<>();

    public ViewTagMap(int id) {
        this.id = id;
    }

    static View host(Object obj) {
        if (obj instanceof View) {
            return (View) obj;
        }
        if (!(obj instanceof Activity)) {
            return null;
        }
        Activity activity = (Activity) obj;
        if (activity.getWindow() != null) {
            return activity.getWindow().getDecorView();
        }
        return null;
    }

    public synchronized V get(Object key) {
        View view = host(key);
        if (view == null) {
            return null;
        }
        return (V) view.getTag(this.id);
    }

    public synchronized boolean isEmpty() {
        return this.keys.isEmpty();
    }

    public synchronized List<K> keySet() {
        return new ArrayList<>(this.keys.keySet());
    }

    public synchronized V put(K key, V value) {
        View view = host(key);
        if (view == null) {
            return null;
        }
        V previous = get(key);
        view.setTag(this.id, value);
        if (value == null) {
            this.keys.remove(key);
        } else {
            this.keys.put(key, Boolean.TRUE);
        }
        return previous;
    }

    public synchronized V remove(K key) {
        return put(key, null);
    }

    public synchronized int size() {
        return this.keys.size();
    }

    public synchronized List<V> values() {
        ArrayList<V> result = new ArrayList<>();
        Iterator<K> it = this.keys.keySet().iterator();
        while (it.hasNext()) {
            V value = get(it.next());
            if (value != null) {
                result.add(value);
            }
        }
        return result;
    }
}
