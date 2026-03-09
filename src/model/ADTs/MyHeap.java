package model.ADTs;

import model.Exceptions.MyException;
import model.Exceptions.NonExistentAddressHeap;
import model.Values.Value;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MyHeap implements IHeap{
    private Map<Integer, Value> heap = new HashMap<>();
    //private int free_address;
    private static int freeLocation = 1;

    public MyHeap() {
        heap = new HashMap<>();
        //free_address = 1;
    }

    public static synchronized void resetCounter() {
        freeLocation = 1;
        //heap.clear();
    }

    public int get_freeLocation(){
        while(address_exists(freeLocation)){
            freeLocation++;
        }
        return freeLocation;
    }

    @Override
    public int allocate(Value value){
        int address = get_freeLocation();
        heap.put(address, value);
        freeLocation++;
        return address; // we need to return the address where the value was stored
    }

    @Override
    public void update(int address, Value value) throws MyException {
        if(!address_exists(address)) {
            throw new NonExistentAddressHeap();
        }
        heap.put(address, value);
    }

    @Override
    public void remove(int address) throws MyException {
        if(!address_exists(address)){
            throw new NonExistentAddressHeap();
        }
        heap.remove(address);
    }

    @Override
    public boolean address_exists(int address) {
        return heap.containsKey(address);
    }

    @Override
    public Value get_value(int address) throws MyException {
        if(!address_exists(address)){
            throw new NonExistentAddressHeap();
        }
        return heap.get(address);
    }

    @Override
    public List<Map.Entry<Integer, Value>> get_content() {
        return new ArrayList<>(heap.entrySet());
    }

    @Override
    public String toString(){
        return heap.toString();
    }
}
