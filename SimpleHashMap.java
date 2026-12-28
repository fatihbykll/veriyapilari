import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Fixed-size bucket array with separate chaining for collisions. */
public class SimpleHashMap<K,V> {
    private static final int CAPACITY = 15;
    private final List<List<Entry<K,V>>> buckets = new ArrayList<>();

    private static final class Entry<K,V> {
        final K key;
        V value;

        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    public SimpleHashMap() {
        for (int i = 0; i < CAPACITY; i++) {
            buckets.add(new ArrayList<>());
        }
    }

    public int getIndex(K key) {
        return Math.floorMod(Objects.hashCode(key), CAPACITY);
    }

    public void put(K key, V value) {
        List<Entry<K,V>> bucket = buckets.get(getIndex(key));
        for (Entry<K,V> entry : bucket) {
            if (Objects.equals(key, entry.key)) {
                entry.value = value;
                return;
            }
        }
        bucket.add(new Entry<>(key, value));
    }

    public V get(K key) {
        for (Entry<K,V> entry : buckets.get(getIndex(key))) {
            if (Objects.equals(key, entry.key)) return entry.value;
        }
        return null;
    }
}
