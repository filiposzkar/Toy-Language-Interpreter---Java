package model.Types;

import model.Values.IntValue;
import model.Values.Value;

public class IntType implements Type {
    @Override
    public boolean equals(Object another){
        if(another instanceof IntType){
            return true;
        }
        else {
            return false;
        }
    }
    @Override
    public String toString(){
        return "int";
    }
    @Override
    public Value default_value(){
        return new IntValue(0);
    }
}
