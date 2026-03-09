package model.Values;

import model.Types.BoolType;
import model.Types.Type;

public class BooleanValue implements Value {
    boolean value;
    public BooleanValue(boolean value){
        this.value = value;
    }
    public boolean get_value() {
        return value;
    }
    public String toString(){
        return String.valueOf(value);
    }
    @Override
    public Type get_type(){
        return new BoolType();
    }
    @Override
    public boolean equal(Object another) {
        if(another instanceof BooleanValue) {
            return true;
        }
        else {
            return false;
        }
    }
}