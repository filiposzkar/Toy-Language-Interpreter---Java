package model.Expressions;

import model.ADTs.MyDictionary;
import model.ADTs.MyHeap;
import model.Exceptions.InvalidOperator;
import model.Exceptions.MyException;
import model.Exceptions.NotBooleanType;
import model.Types.BoolType;
import model.Types.Type;
import model.Values.BooleanValue;
import model.Values.Value;

public class LogicExpr implements Expression{
    private Expression exp1;
    private Expression exp2;
    private int operator;

    public LogicExpr(Expression exp1, Expression exp2, int operator){
        this.exp1 = exp1;
        this.exp2 = exp2;
        this.operator = operator; //1 is &&, 2 is ||
    }
    public Expression get_exp1(){
        return this.exp1;
    }
    public Expression get_exp2(){
        return this.exp2;
    }
    public int get_operator(){
        return this.operator;
    }

    @Override
    public Value eval(MyDictionary<String, Value> symTbl, MyHeap heap) throws MyException {
        Value v1 = exp1.eval(symTbl, heap);
        if(!v1.get_type().equals(new BoolType())){
            throw new NotBooleanType();
        }
        Value v2 = exp2.eval(symTbl, heap);
        if(!v2.get_type().equals(new BoolType())){
            throw new NotBooleanType();
        }
        //because v1 and v2 are of type Value and don't have get_value() methods
        boolean b1 = ((BooleanValue)v1).get_value();
        boolean b2 = ((BooleanValue)v2).get_value();

        BooleanValue res = new BooleanValue(false);
        if(this.operator == 1){
            res = new BooleanValue(b1 && b2);
        }
        else if(this.operator == 2){
            res = new BooleanValue(b1 || b2);
        }
        else{
            throw new InvalidOperator();
        }
        return res;
    }

    @Override
    public String toString(){
        return this.exp1.toString() + " " + this.operator + " " + this.exp2.toString();
    }

    @Override
    public Expression deepCopy() {
        return new LogicExpr(exp1.deepCopy(), exp2.deepCopy(), operator);
    }

    @Override
    public Type typechecker(MyDictionary<String, Type> typeEnv) throws MyException {
        Type t1, t2;
        t1 = exp1.typechecker(typeEnv);
        t2 = exp2.typechecker(typeEnv);

        if(!t1.equals(new BoolType())){
            throw new MyException("first operand is not boolean");
        }
        if(!t2.equals(new BoolType())){
            throw new MyException("second operand is not boolean");
        }
        return new BoolType();
    }
}
