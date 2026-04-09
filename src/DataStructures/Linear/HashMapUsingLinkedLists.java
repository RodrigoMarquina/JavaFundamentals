package DataStructures.Linear;

public class HashMapUsingLinkedLists<K, V> {
    int capacity = 2;
    Bucket bucketHead;

    public HashMapUsingLinkedLists(K key, V value) {
        bucketHead = new Bucket(key, value);
    }

    public static class HashNode<K,V> {
        K key;
        V value;
        HashNode<K, V> next;
        public HashNode(K key, V value){
            this.key = key;
            this.value = value;
        }
    }

    public class Bucket {
        int size;
        int index;
        HashNode<K, V> hashHead;
        public Bucket(K key, V value){
            hashHead = new HashNode<>(key, value);
            size = 1;
        }
    }

    public static void main(String[] args) {
        HashMapUsingLinkedLists<Integer, Integer> hashMap = new HashMapUsingLinkedLists<>(1, 2);
        System.out.println(hashMap.bucketHead.hashHead.value);
    }
}
