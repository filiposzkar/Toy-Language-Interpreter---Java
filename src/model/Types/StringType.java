package model.Types;
import model.Values.StringValue;
import model.Values.Value;

public class StringType implements Type{
    @Override
    public boolean equals(Object another) {
        if(another instanceof StringType){
            return true;
        }
        return false;
    }
    @Override
    public String toString(){
        return "string";
    }
    @Override
    public Value default_value(){
        return new StringValue("");
    }
}
