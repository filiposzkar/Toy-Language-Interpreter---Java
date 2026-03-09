package model.Types;

import model.Values.BooleanValue;
import model.Values.Value;

public class BoolType implements Type {
    @Override
    public boolean equals(Object another){
        if(another instanceof BoolType){
            return true;
        }
        else{
            return false;
        }
    }
    @Override
    public String toString(){
        return "bool";
    }

    @Override
    public Value default_value(){
        return new BooleanValue(false);
    }
}
