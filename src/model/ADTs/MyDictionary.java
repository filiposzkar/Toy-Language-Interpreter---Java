package model.ADTs;
import model.Exceptions.MyException;
import model.Exceptions.NonExistentKey;
import model.Values.Value;

import java.util.*;

public class MyDictionary<K, V> implements IDictionary<K, V> {
    //Map is an interface in the Java Collection, and we cannot instantiate an interface directly: Map<K, V> = new Map<>(); ERROR!
    //because intefaces are just a set of "rules", not objects
    //HashMap is a class that implements all the methods required by Map
    private Map<K, V> map = new HashMap<>();
    public MyDictionary() {
        this.map = new HashMap<>(); // Initialize with an empty map
    }
    public MyDictionary(Map<K, V> mapData) {
        this.map = mapData;
    }

    @Override
    public void put(K key, V value){
        map.put(key, value);
    }
    @Override
    public void update(K key, V value){
        map.put(key, value); //put() will update the value of the given key, if the given key already exists and has a value associated to it
    }
    @Override
    public V get_value(K key) throws MyException {
        if(!key_exists(key)){
            throw new NonExistentKey();
        }
        return map.get(key);
    }
    @Override
    public boolean key_exists(K key){
        return map.containsKey(key);
    }
    @Override
    public String toString(){
        return map.toString();
    }
    @Override
    public List<Map.Entry<K, V>> get_content(){ //Map.Entry<K, V> is a small object representing a one entry from the dictionary
        return new ArrayList<>(map.entrySet()); //entrySet() returns a set containing all the entries from the dictionary
    }
    @Override
    public void remove(K key) throws MyException {
        if(!key_exists(key)){
            throw new NonExistentKey();
        }
        map.remove(key);
    }

    @Override
    public List<V> all_values(){
        return new ArrayList<>(map.values());
    }

    @Override
    public MyDictionary<K, V> copy() {
//        MyDictionary<K, V> new_dictionary = new MyDictionary<>();
//        new_dictionary.map = new HashMap<>(this.map); //copying all the key-value pairs from the current map into the new dictionary
//        return new_dictionary;

        Map<K, V> newMap = new HashMap<>();
        for (Map.Entry<K, V> entry : this.map.entrySet()){
            newMap.put(entry.getKey(), entry.getValue());
        }
        return new MyDictionary<>(newMap);
    }

}
