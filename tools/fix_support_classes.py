#!/usr/bin/env python3
"""Repair jadx type-inference damage in small generic support classes.

JADX loses the generic type variables of TagMap/WeakVals (renamed to
ViewTagMap/WeakValMap).  Rebuild them from the recovered behaviour with
correct Java signatures and no opaque/boolean-int artifacts.
"""
import pathlib, sys

VIEWTAGMAP = '''package me.lazy;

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
'''

WEAKVALMAP = '''package me.lazy;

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
'''

def main():
    if len(sys.argv) < 2:
        print('usage: fix_support_classes.py <src_dir>')
        return 1
    root = pathlib.Path(sys.argv[1])
    n = 0
    for p in sorted(root.rglob('*.java')):
        if p.name == 'ViewTagMap.java':
            p.write_text(VIEWTAGMAP, encoding='utf-8'); n += 1
        elif p.name == 'WeakValMap.java':
            p.write_text(WEAKVALMAP, encoding='utf-8'); n += 1
    print(f'fix_support_classes: rebuilt {n} support class files')
    return 0

if __name__ == '__main__':
    sys.exit(main())
