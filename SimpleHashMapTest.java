import java.util.Objects;

public class SimpleHashMapTest {
    private static void check(Object expected, Object actual) {
        if (!Objects.equals(expected, actual)) throw new AssertionError(actual);
    }
    public static void main(String[] args) {
        SimpleHashMap<Integer, String> map = new SimpleHashMap<>();
        check(null, map.get(1));
        map.put(1, "first");
        map.put(16, "second");
        check("first", map.get(1));
        check("second", map.get(16));
        check(null, map.get(31));
        map.put(1, "updated");
        check("updated", map.get(1));
        map.put(Integer.MIN_VALUE, "min");
        check("min", map.get(Integer.MIN_VALUE));
        map.put(null, "null key");
        check("null key", map.get(null));
        System.out.println("7 checks passed");
    }
}
