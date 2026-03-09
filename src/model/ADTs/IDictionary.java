package model.ADTs;

import model.Exceptions.MyException;

import java.util.Collection;
import java.util.List;
import java.util.Map;

public interface IDictionary<K, V> {
    void put(K key, V value);
    void update(K key, V value);
    V get_value(K key) throws MyException;
    boolean key_exists(K key);
    String toString();
    List<Map.Entry<K, V>> get_content();
    void remove(K key) throws MyException;
    List<V> all_values();
    MyDictionary<K, V> copy();
}
