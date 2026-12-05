package semester1.practice14.task21;

import java.util.*;

public class FrequencyCounter<T> {
    private final Map<T, Integer> counts = new HashMap<>();
    public void record(T item) {
        if (item != null) {counts.merge(item, 1, Integer::sum);}}
    public int getCount(T item) {
        if (item == null) {return 0;}
        return counts.getOrDefault(item, 0);}
    public T getMostFrequent() {T bestItem = null;
        int maxCount = 0;
        for (Map.Entry<T, Integer> entry : counts.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                bestItem = entry.getKey();}
        }return bestItem;
    }
    public static <E extends Comparable<E>> TreeMap<E, Integer> toSortedTreeMap(FrequencyCounter<E> counter) {
        return new TreeMap<>(counter.counts);}
}

