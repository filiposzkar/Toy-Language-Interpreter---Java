package model.Expressions;

import model.ADTs.MyDictionary;
import model.ADTs.MyHeap;
import model.Exceptions.MyException;
import model.Exceptions.NonExistentKey;
import model.Types.Type;
import model.Values.Value;

public class VariableExpr implements Expression{
    private String name;

    public VariableExpr(String name){
        this.name = name;
    }
    public String get_name(){
        return this.name;
    }
    @Override
    public Value eval(MyDictionary<String, Value> symTbl, MyHeap heap) throws MyException {
        if(!symTbl.key_exists(name)){
            throw new NonExistentKey();
        }
        return symTbl.get_value(name);
    }
    @Override
    public String toString() {
        return name;
    }
    @Override
    public Expression deepCopy() {
        return new VariableExpr(name);
    }
    @Override
    public Type typechecker(MyDictionary<String, Type> typeEnv) throws MyException {
        if(!typeEnv.key_exists(name)){
            throw new NonExistentKey();
        }
        return typeEnv.get_value(name);
    }

}
