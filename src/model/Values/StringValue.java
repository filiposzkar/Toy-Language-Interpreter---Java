package model.Values;
import model.Types.StringType;
import model.Types.Type;

public class StringValue implements Value {
    String value;
    public StringValue(String value) {
        this.value = value;
    }
    public String get_value(){
        return this.value;
    }
    public String toString(){
        return String.valueOf(value);
    }
    @Override
    public Type get_type(){
        return new StringType();
    }
    @Override
    public boolean equal(Object another) {
        if(another instanceof StringValue) {
            return true;
        }
        else {
            return false;
        }
    }
}
