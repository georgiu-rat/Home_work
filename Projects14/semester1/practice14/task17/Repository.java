package semester1.practice14.task17;
import java.util.*;
public class Repository<K, V> {
    private final Map<K, V> storage = new LinkedHashMap<>();
    public void save(K id, V entity) {
        if (id != null && entity != null) {
            storage.put(id, entity);}}
    public V findById(K id) {return storage.get(id);}
    public boolean deleteById(K id) {return storage.remove(id) != null;}
    public Map<K, V> findAllSnapshot() {return new LinkedHashMap<>(storage);}
}
