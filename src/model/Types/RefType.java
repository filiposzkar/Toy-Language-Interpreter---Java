package model.Types;

import model.Values.RefValue;
import model.Values.StringValue;
import model.Values.Value;

public class RefType implements Type {
    private Type inner;
    public RefType(Type inner) {
        this.inner = inner;
    }
    public Type get_inner() {
        return this.inner;
    }

    @Override
    public boolean equals(Object another) {
        if(another instanceof RefType){
            return inner.equals(((RefType) another).get_inner());
        }
        return false;
    }
    @Override
    public String toString(){
        return "Ref(" + inner.toString() + ")";
    }
    @Override
    public Value default_value(){
        return new RefValue(0, inner);
    }
}
