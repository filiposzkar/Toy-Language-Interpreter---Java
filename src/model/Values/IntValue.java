package model.Values;

import model.Types.IntType;
import model.Types.Type;

public class IntValue implements Value {
    int value;
    public IntValue(int value){
        this.value = value;
    }
    public int get_value(){
        return value;
    }
    public String toString(){ //returns the value in string form
        return String.valueOf(value);
    }
    @Override
    public Type get_type(){
        return new IntType(); //cannot simply return "int", because we work with objects
    }
    @Override
    public boolean equal(Object another) {
        if(another instanceof IntValue) {
            return true;
        }
        else {
            return false;
        }
    }
}
