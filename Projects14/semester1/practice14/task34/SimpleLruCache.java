package semester1.practice14.task34;

import java.util.*;

public class SimpleLruCache<K, V> extends LinkedHashMap<K, V> {
    private final int maxCapacity;
    private int hits = 0;
    private int misses = 0;
    public SimpleLruCache(int maxCapacity) {
        super(Math.max(4, maxCapacity + 1), 0.75f, true);
        this.maxCapacity = maxCapacity;
    }
    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > maxCapacity;
    }
    public V fetch(K key) {
        V value = super.get(key);
        if (value != null) {
            hits++;
        } else {
            misses++;
        }
        return value;
    }
    public double getHitRate() {
        int total = hits + misses;
        if (total == 0) {
            return 0.0;
        }
        return (double) hits / total;
    }
    public int getHits() {
        return hits;
    }
    public int getMisses() {
        return misses;
    }
}

