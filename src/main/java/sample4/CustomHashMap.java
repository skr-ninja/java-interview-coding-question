package sample4;

public class CustomHashMap<K,V> {

    private Node<K,V>[] buckets;
    int capacity=16;

    static class Node<K, V> {
        K key;
        V value;
        Node<K, V> next;

        public Node(K key, V value) {
            this.key = key;
            this.value = value;
        }

    }

    @SuppressWarnings("unchecked")
    public CustomHashMap() {
        buckets = new Node[capacity];
        System.out.println("Buckets created: " + buckets.length);
    }

    private int getBucketIndex(K key) {
        int index = Math.abs(key.hashCode()) % capacity;
        System.out.println("Bucket index: " + index);
        return index;
    }

    public void put(K key, V value) {
        int index = getBucketIndex(key);
        Node<K, V> head = buckets[index];

        // Check the key is already exists -Update
        while (head != null) {
            if (head.key.equals(key)) {
                head.value = value;
                return;
            }
            head =head.next;

       // Key the not found - Insert new node at head

            Node<K,V> newNode = new Node<>(key, value);
            newNode.next = head;
            buckets[index] = newNode;

        }
    }

    public V get(K key) {
        int index = getBucketIndex(key);
        Node<K, V> head = buckets[index];
        while (head != null) {
            if (head.key.equals(key)) {
                return head.value;
            }
            head = head.next;
        }
        return null;
    }

   public V remove(K key) {
        int index = getBucketIndex(key);
        Node<K, V> head = buckets[index];
        Node<K, V> prev = head;
        while (head != null) {
            if (head.key.equals(key)) {
                if (prev==null) {
                    buckets[index] = head.next;
                }
                else {
                    prev.next = head.next;
                }

                return head.value;
            }
            prev = head;
            head = head.next;
        }
        return null;
   }


}
