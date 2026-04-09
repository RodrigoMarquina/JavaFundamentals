package DataStructures.Linear;

import java.security.Key;

public class Hash<K, V>{
    int capacity = 10;
    public Hash(K key, V value){
        //Bucket bucket = new Bucket(key, value);
    }

    public static class HashNode<K, V>{
        K key;
        V value;
        HashNode<K,V> next;

        public HashNode(K key, V value){
            this.key = key;
            this.value = value;
        }
    }

    public class Bucket {
        HashNode<K,V> head;
        int size;
        public Bucket(){
            //head = new HashNode<K,V>(ke);
            this.size = 1;
        }
    }

    public void put(K key, V value){
        HashNode<K,V> node = new HashNode<>(key, value);
    }

    public static void main(String[] args) {
        Hash<String, Integer> hashMap = new Hash<>("",1);

    }
}
