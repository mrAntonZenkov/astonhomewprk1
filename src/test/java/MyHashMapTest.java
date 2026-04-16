import org.example.MyHashMap;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Objects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MyHashMapTest {

    private MyHashMap<String, Integer> map;

    @BeforeEach
    void setUp() {
        map = new MyHashMap<>();
    }

    @Test
    void testPutAndGet() {
        map.put("one", 1);
        map.put("two", 2);

        assertEquals(1, map.get("one"));
        assertEquals(2, map.get("two"));
        assertNull(map.get("three"));
    }

    @Test
    void testUpdateValue() {
        map.put("one", 1);
        map.put("one", 10);

        assertEquals(10, map.get("one"));
        assertEquals(1, map.size());
    }

    @Test
    void testRemove() {
        map.put("one", 1);
        map.put("two", 2);

        assertEquals(1, map.remove("one"));
        assertNull(map.get("one"));
        assertEquals(1, map.size());

        assertNull(map.remove("unknown"));
    }

    @Test
    void testSizeAndIsEmpty() {
        assertTrue(map.isEmpty());

        map.put("one", 1);
        assertFalse(map.isEmpty());
        assertEquals(1, map.size());

        map.put("two", 2);
        assertEquals(2, map.size());

        map.remove("one");
        assertEquals(1, map.size());
    }

    @Test
    void testResize() {
        for (int i = 0; i < 20; i++) {
            map.put("key" + i, i);
        }

        assertEquals(20, map.size());

        for (int i = 0; i < 20; i++) {
            assertEquals(i, map.get("key" + i));
        }
    }

    @Test
    void testNullKeysAndValues() {
        map.put(null, 1);
        map.put("nullValue", null);

        assertEquals(1, map.get(null));
        assertNull(map.get("nullValue"));

        assertEquals(2, map.size());
    }

    static class BadHash {
        String value;

        BadHash(String value) {
            this.value = value;
        }

        @Override
        public int hashCode() {
            return 1; // всегда одинаковый hash
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof BadHash)) return false;
            BadHash that = (BadHash) o;
            return Objects.equals(value, that.value);
        }
    }

    @Test
    void testCollisions() {
        MyHashMap<BadHash, Integer> map = new MyHashMap<>();

        BadHash k1 = new BadHash("one");
        BadHash k2 = new BadHash("two");
        BadHash k3 = new BadHash("three");

        map.put(k1, 1);
        map.put(k2, 2);
        map.put(k3, 3);

        assertEquals(1, map.get(k1));
        assertEquals(2, map.get(k2));
        assertEquals(3, map.get(k3));

        assertEquals(3, map.size());
    }
}
