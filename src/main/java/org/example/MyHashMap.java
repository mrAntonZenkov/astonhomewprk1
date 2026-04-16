package org.example;

import java.util.Objects;

public class MyHashMap<K, V> {

    private static final int INITIAL_CAPACITY = 16;
    private static final double LOAD_FACTOR = 0.75;

    private Entry<K, V>[] buckets;
    private int size;

    public MyHashMap() {
        buckets = new Entry[INITIAL_CAPACITY];
    }

    private static class Entry<K, V> {
        final K key;
        V value;
        Entry<K, V> next;

        Entry(K key, V value, Entry<K, V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private int getBucketIndex(K key, int capacity) {
        int hash = Objects.hashCode(key);
        return (hash & Integer.MAX_VALUE) % capacity;
    }

    private int getBucketIndex(K key) {
        return getBucketIndex(key, buckets.length);
    }

    public void put(K key, V value) {
        int index = getBucketIndex(key);

        Entry<K, V> head = buckets[index];

        for (Entry<K, V> current = head; current != null; current = current.next) {
            if (Objects.equals(current.key, key)) {
                current.value = value;
                return;
            }
        }

        buckets[index] = new Entry<>(key, value, head);
        size++;

        if ((double) size / buckets.length > LOAD_FACTOR) {
            resize();
        }
    }

    public V get(K key) {
        int index = getBucketIndex(key);

        for (Entry<K, V> current = buckets[index]; current != null; current = current.next) {
            if (Objects.equals(current.key, key)) {
                return current.value;
            }
        }

        return null;
    }

    public V remove(K key) {
        int index = getBucketIndex(key);

        Entry<K, V> current = buckets[index];
        Entry<K, V> prev = null;

        while (current != null) {
            if (Objects.equals(current.key, key)) {
                if (prev == null) {
                    buckets[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                size--;
                return current.value;
            }
            prev = current;
            current = current.next;
        }

        return null;
    }

    private void resize() {
        Entry<K, V>[] oldBuckets = buckets;
        int newCapacity = oldBuckets.length * 2;

        buckets = new Entry[newCapacity];

        for (Entry<K, V> head : oldBuckets) {
            while (head != null) {
                Entry<K, V> next = head.next;

                int newIndex = getBucketIndex(head.key, newCapacity);

                head.next = buckets[newIndex];
                buckets[newIndex] = head;

                head = next;
            }
        }
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
