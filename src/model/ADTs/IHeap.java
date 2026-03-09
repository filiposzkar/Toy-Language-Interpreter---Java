package model.ADTs;

import model.Exceptions.MyException;
import model.Values.Value;

import java.util.List;
import java.util.Map;

public interface IHeap {
    int allocate(Value value);
    void update(int address, Value value) throws MyException;
    void remove(int address) throws MyException;
    boolean address_exists(int address);
    Value get_value(int address) throws MyException;
    List<Map.Entry<Integer, Value>> get_content();
    String toString();
}
