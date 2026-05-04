package com.github.cl_journeyor.jjnor;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public class DynMap implements Map<Object, Object> {
    private final HashMap<Object, Object> map;

    public DynMap() {
        map = new HashMap<>();
    }

    public <T> T getAs(Class<T> type, Object key) {
        Objects.requireNonNull(type, "type cannot be null");

        Object valueMaybe = map.get(key);

        if (valueMaybe == null) {
            return null;
        }
        if (valueMaybe.getClass().equals(type)) {
            return (T)valueMaybe;
        }

        return null;
    }

    public <T> T getAs(Class<T> type, Object key, T defaultVal) {
        Objects.requireNonNull(type, "type cannot be null");

        Object valueMaybe = map.get(key);

        if (valueMaybe == null) {
            return defaultVal;
        }
        if (valueMaybe.getClass().equals(type)) {
            return (T)valueMaybe;
        }

        return defaultVal;
    }

    public DynMap with(Object key, Object value) {
        map.put(key, value);
        return this;
    }

    // Interface implementations

    @Override
    public int size() {
        return map.size();
    }

    @Override
    public boolean isEmpty() {
        return map.isEmpty();
    }

    @Override
    public boolean containsKey(Object key) {
        return map.containsKey(key);
    }

    @Override
    public boolean containsValue(Object value) {
        return map.containsValue(value);
    }

    @Override
    public Object get(Object key) {
        return map.get(key);
    }

    @Override
    public Object put(Object key, Object value) {
        return map.put(key, value);
    }

    @Override
    public Object remove(Object key) {
        return map.remove(key);
    }

    @Override
    public void putAll(Map<? extends Object, ? extends Object> m) {
        map.putAll(m);
    }

    @Override
    public void clear() {
        map.clear();
    }

    @Override
    public Set<Object> keySet() {
        return map.keySet();
    }

    @Override
    public Collection<Object> values() {
        return map.values();
    }

    @Override
    public Set<Entry<Object, Object>> entrySet() {
        return map.entrySet();
    }

    // Object overrides

    @Override
    public boolean equals(Object other) {
        return other instanceof DynMap dm && map.equals(dm.map);
    }

    @Override
    public int hashCode() {
        return map.hashCode();
    }

    @Override
    public String toString() {
        return map.toString();
    }
}
