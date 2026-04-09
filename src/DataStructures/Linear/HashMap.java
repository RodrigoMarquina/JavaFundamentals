package DataStructures.Linear;

public class HashMap<K, V> {
    int capacity = 1;
    BucketList<K, V>[] buckets;
    int index;

    @SuppressWarnings("unchecked")
    public HashMap(){
        buckets = (BucketList<K, V>[]) new BucketList[capacity];
        for(int i = 0; i < capacity; i++){
            buckets[i] = new BucketList<K, V>();
        }
    }

    public void put(K key, V value){
        index = Math.abs(key.hashCode() % capacity);
        HashNode<K,V> HashNode = new HashNode<>(key, value);
        BucketList<K, V> bucket = buckets[index];

        if(bucket.head == null){
            bucket.head = HashNode;
        } else {
            HashNode<K, V> aux = bucket.head;
            while(true){
                if(aux.key.equals(key)){
                    aux.value = value;
                    return;
                }
                if(aux.next == null){
                    aux.next = HashNode;
                    break;
                }
                aux = aux.next;
            }
        }
        bucket.size++;
        if (bucket.size > 3) {
            rehash();
        }
    }

    public V get(K key){
        index = Math.abs(key.hashCode() % capacity);
        HashNode<K, V> aux = buckets[index].head;
        while(aux != null){
            if(aux.key.equals(key)){
                return aux.value;
            }
            aux = aux.next;
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    public void rehash(){
        int oldCapacity = capacity;
        capacity = capacity * 7;
        BucketList<K, V>[] oldBuckets = buckets;

        buckets = (BucketList<K, V>[]) new BucketList[capacity];
        for(int i = 0; i < capacity; i++){
            buckets[i] = new BucketList<>();
        }

        for(int i = 0; i < oldCapacity; i++){
            HashNode<K, V> aux = oldBuckets[i].head;
            while(aux != null){
                put(aux.key, aux.value);
                aux = aux.next;
            }
        }
        System.out.println("Rehashed to new capacity " + capacity);
    }

    public static class BucketList<K, V>{
        HashNode<K, V> head;
        int size = 0;
    }

    public static class HashNode<K, V>{
        HashNode<K, V> next;
        K key;
        V value;
        public HashNode(K key, V value){
            this.key = key;
            this.value = value;
        }
    }

    public static void main(String[] args) {
        HashMap<Integer, Integer> list = new HashMap<>();
        HashMap<String, Integer> list2 = new HashMap<>();
        list.put(1,9);
        list.put(1,8);
        list.put(1,2);
        list.put(1,3);
        list.get(1);
        list2.put("!", 1);
        list2.put("?", 2);
        System.out.println(list2.get("?"));
    }

}
