package model.Values;

import model.Types.RefType;
import model.Types.StringType;
import model.Types.Type;

import java.sql.Ref;

public class RefValue implements Value {
    private int address;
    private Type locationType;

    public RefValue(int address, Type locationType) {
        this.address = address;
        this.locationType = locationType;
    }
    public int get_address(){
        return this.address;
    }
    public Type get_locationType(){
        return locationType;
    }

    public String toString(){
        return "Ref(" + address + ", " + locationType + ")";
    }

    @Override
    public Type get_type(){
        return new RefType(locationType);
    }
    @Override
    public boolean equal(Object another) {
        if(another instanceof RefValue) {
            return true;
        }
        else {
            return false;
        }
    }
}
