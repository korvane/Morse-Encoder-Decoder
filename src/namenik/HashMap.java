/*
 * Course: CSC-1120
 * ASSIGNMENT
 * CLASS
 * Name: Sean Jones
 * Last Updated:
 */
package namenik;

import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * A simple implementation of a Hashmap using Chained Addressing
 * @param <K> the element type of the key
 * @param <V> the element type of the value
 */
public class HashMap<K, V> implements Map<K, V> {
    private static class HashMapEntry<K, V> implements Map.Entry<K, V> {
        private final K key;
        private V value;

        private HashMapEntry(K key, V value) {
            this.key = key;
            this.value = value;
        }

        @Override
        public K getKey() {
            return key;
        }

        @Override
        public V getValue() {
            return value;
        }

        @Override
        public V setValue(V value) {
            V old = this.value;
            this.value = value;
            return old;
        }

        @Override
        public String toString() {
            return "key=" + key + " value=" + value;
        }
    }

    private static final double LOAD_FACTOR_THRESHOLD = 2.5;
    private LinkedList<HashMapEntry<K, V>>[] entries;
    private int size;

    /**
     * No-param constructor that sets the starting backing array length at 11
     */
    @SuppressWarnings("unchecked")
    public HashMap() {
        final int startingCapacity = 1024; //1024?
        entries = new LinkedList[startingCapacity];
        size = 0;
    }


    /**
     * size
     * @return size
     */
    public int size() {
        return size;
    }

    
    public boolean isEmpty() {
        return size == 0;
    }


    /**
     * contains key
     * @param key key
     * @return booelan
     */
    public boolean containsKey(Object key) {
        if(key == null) {
            return false;
        }
        int index = findIndex(key);
        if(entries[index] != null) {
            for (HashMapEntry<K, V> e : entries[index]) {
                if (Objects.equals(e.key, key)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Contains value
     * @param value value
     * @return boolean
     */
    public boolean containsValue(Object value) {
        for(LinkedList<HashMapEntry<K, V>> list : entries) {
            if(list != null) {
                for(HashMapEntry<K, V> e : list) {
                    if(Objects.equals(e.value, value)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /**
     * get
     * @param key key
     * @return value
     */
    public V get(Object key) {
        if(key == null) {
            return null;
        }
        int index = findIndex(key);
        if(entries[index] != null) {
            for(HashMapEntry<K, V> e : entries[index]) {
                if(Objects.equals(e.key, key)) {
                    return e.value;
                }
            }
        }
        return null;
    }

    /**
     * put
     * @param key key
     * @param value value
     * @return Value
     */
    @Override
    public V put(K key, V value) {
        if(key != null) {
            if ((double) size / entries.length >= LOAD_FACTOR_THRESHOLD) {
                rehash();
            }
            int index = findIndex(key);
            if (entries[index] == null) {
                entries[index] = new LinkedList<>();
            }
            for (HashMapEntry<K, V> e : entries[index]) {
                if (e.key.equals(key)) {
                    V result = e.value;
                    e.value = value;
                    return result;
                }
            }
            entries[index].add(new HashMapEntry<>(key, value));
            ++size;
        }
        return null;
    }

    /**
     * remove
     * @param key key
     * @return value
     */
    @Override
    public V remove(Object key) {
        if(key != null) {
            int index = findIndex(key);
            if(entries[index] != null) {
                for(HashMapEntry<K, V> e : entries[index]) {
                    if(e.key.equals(key)) {
                        entries[index].remove(e);
                        --size;
                        return e.value;
                    }
                }
            }
        }
        return null;
    }

    /**
     * Copies all of the mappings from the specified map to this map
     * (optional operation).  The effect of this call is equivalent to that
     * of calling {@link #put(Object, Object) put(k, v)} on this map once
     * for each mapping from key {@code k} to value {@code v} in the
     * specified map.  The behavior of this operation is undefined if the specified map
     * is modified while the operation is in progress. If the specified map has a defined
     * <a href="SequencedCollection.html#encounter">encounter order</a>,
     * processing of its mappings generally occurs in that order.
     *
     * @param m mappings to be stored in this map
     * @throws UnsupportedOperationException if the {@code putAll} operation
     *                                       is not supported by this map
     * @throws ClassCastException            if the class of a key or value in the
     *                                       specified map prevents it from being stored in this map
     * @throws NullPointerException          if the specified map is null, or if
     *                                       this map does not permit null keys or values, and the
     *                                       specified map contains null keys or values
     * @throws IllegalArgumentException      if some property of a key or value in
     *                                       the specified map prevents it from being stored in
     *
     */
    @Override
    public void putAll(Map<? extends K, ? extends V> m) {
        
    }


    /**
     * clear
     */
    public void clear() {
        for(int i = 0; i < entries.length; i++) {
            if(entries[i] != null){
                entries[i].clear();
            }
        }
        size = 0;
    }

    /**
     * Returns a {@link Set} view of the keys contained in this map.
     * The set is backed by the map, so changes to the map are
     * reflected in the set, and vice-versa.  If the map is modified
     * while an iteration over the set is in progress (except through
     * the iterator's own {@code remove} operation), the results of
     * the iteration are undefined.  The set supports element removal,
     * which removes the corresponding mapping from the map, via the
     * {@code Iterator.remove}, {@code Set.remove},
     * {@code removeAll}, {@code retainAll}, and {@code clear}
     * operations.  It does not support the {@code add} or {@code addAll}
     * operations.
     *
     * @return a set view of the keys contained in this map
     */
    @Override
    public Set<K> keySet() {
        return Set.of();
    }

    /**
     * Returns a {@link Collection} view of the values contained in this map.
     * The collection is backed by the map, so changes to the map are
     * reflected in the collection, and vice-versa.  If the map is
     * modified while an iteration over the collection is in progress
     * (except through the iterator's own {@code remove} operation),
     * the results of the iteration are undefined.  The collection
     * supports element removal, which removes the corresponding
     * mapping from the map, via the {@code Iterator.remove},
     * {@code Collection.remove}, {@code removeAll},
     * {@code retainAll} and {@code clear} operations.  It does not
     * support the {@code add} or {@code addAll} operations.
     *
     * @return a collection view of the values contained in this map
     */
    @Override
    public Collection<V> values() {
        return List.of();
    }

    /**
     * Returns a {@link Set} view of the mappings contained in this map.
     * The set is backed by the map, so changes to the map are
     * reflected in the set, and vice-versa.  If the map is modified
     * while an iteration over the set is in progress (except through
     * the iterator's own {@code remove} operation, or through the
     * {@code setValue} operation on a map HashMapEntry returned by the
     * iterator) the results of the iteration are undefined.  The set
     * supports element removal, which removes the corresponding
     * mapping from the map, via the {@code Iterator.remove},
     * {@code Set.remove}, {@code removeAll}, {@code retainAll} and
     * {@code clear} operations.  It does not support the
     * {@code add} or {@code addAll} operations.
     *
     * @return a set view of the mappings contained in this map
     */
    @Override
    public Set<Map.Entry<K, V>> entrySet() {
        return Set.of();
    }


    private int findIndex(Object key) {
        int index = key.hashCode() % this.entries.length;
        if(index < 0) {
            index += this.entries.length;
        }
        return index;
    }

    @SuppressWarnings("unchecked")
    private void rehash() {
        LinkedList<HashMapEntry<K, V>>[] old = entries;
        entries = new LinkedList[old.length * 2];
        size = 0;
        for(LinkedList<HashMapEntry<K, V>> list : old) {
            if(list != null) {
                for(HashMapEntry<K, V> e : list) {
                    this.put(e.key, e.value);
                }
            }
        }
    }

    @Override
    public String toString() {
        String ts = "{";
        for (LinkedList<HashMapEntry<K, V>> entry : entries) {
            if(entry != null) {
                for (HashMapEntry<K, V> ent : entry) {
                    if (ent.key != null) {
                        if (ent.value == null) {
                            ts += "null, ";
                        } else {
                            ts += ent.key + "=" + ent.value + ", ";
                        }
                    }
                }
            }
        }
        return ts.substring(0, ts.length()-2) + "}";
    }
}