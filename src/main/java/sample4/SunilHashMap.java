package sample4;

import java.util.Arrays;

public class SunilHashMap<K, V> {

    static class Node<K, V> {
        K key;
        V value;
        Node<K, V> next;

        public Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private Node<K, V>[] buckets;
    private int capacity = 16;

    public SunilHashMap() {
        buckets = new Node[capacity];
        System.out.println("SunilHashMap created : " + Arrays.toString(buckets));
    }

    static int hash(Object key) {
        int h;
        return(key==null)? 0:(h=key.hashCode()) ^ (h >>> 16);
    }

    private int getBucketIndex(K key) {
        int hash = hash(key);
        System.out.println("SunilHashMap hash value : "+hash);
        int index = hash%(capacity-1);
        System.out.println("SunilHashMap index value : "+index);
        return index;
    }


    public void put (K key, V value) {
        int bucketIndex = getBucketIndex(key);
        Node<K,V> head = buckets[bucketIndex];

        // when updating key is already exists
        while (head != null) {
            if(head.key.equals(key)) {
                head.value =value;
                return;
            }
            head =head.next;
        }

        // Insert at the head of bucket
        Node<K,V> newNode = new Node<K,V>(key, value);
        newNode.next = buckets[bucketIndex];
        buckets[bucketIndex] = newNode;

        System.out.println("SunilHashMap bucket index value : "+Arrays.toString(buckets));
    }
}

