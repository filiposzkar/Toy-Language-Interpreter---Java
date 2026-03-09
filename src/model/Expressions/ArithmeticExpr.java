package model.Expressions;

import model.ADTs.MyDictionary;
import model.ADTs.MyHeap;
import model.Exceptions.DivisionByZero;
import model.Exceptions.MyException;
import model.Exceptions.NotIntegerType;
import model.Types.BoolType;
import model.Types.IntType;
import model.Types.Type;
import model.Values.IntValue;
import model.Values.Value;

public class ArithmeticExpr implements Expression{
    private Expression exp1;
    private Expression exp2;
    private int operator; // 1 is minus, 2 is plus, 3 is multiplication, 4 is division
    //here, we want our fields private because they are internal details of an arithmetical expression, and no other class should have access to them

    public ArithmeticExpr(Expression exp1, Expression exp2, int operator){
        this.exp1 = exp1;
        this.exp2 = exp2;
        this.operator = operator;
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

    //public String toString(){}
    @Override
    public Value eval(MyDictionary<String, Value> symTbl, MyHeap heap) throws MyException {
        Value v1 = exp1.eval(symTbl, heap); //here, we have a recursive behaviour
        Value v2 = exp2.eval(symTbl, heap); //for instance, let's say we have the expression: (2 + 3) * 4
        // then, exp1 = 2 + 3 and exp2 = 4; exp1 will call eval, and we will have a new exp1 = 2 and exp2 = 3, forming a tree

        //making sure that they actually are integers
        if(!v1.get_type().equals(new IntType())){
            throw new NotIntegerType();
        }
        if(!v2.get_type().equals(new IntType())){
            throw new NotIntegerType();
        }

        //v1 and v2 are like boxes that hold integers
        //to compute them, we need to "open" the boxes and compute the integers, because v1 and v2 are Value,
        //and Value doesn't have a get_value() method
        //int first_number, second_number;
        int first_number = ((IntValue)v1).get_value();
        int second_number = ((IntValue)v2).get_value();

        IntValue res = new IntValue(0);
        if(this.operator == 1){
            res = new IntValue(first_number + second_number);
        }
        else if(this.operator == 2){
            res = new IntValue(first_number - second_number);
        }
        else if(this.operator == 3){
            res = new IntValue(first_number * second_number);
        }
        else if(this.operator == 4){
            if(second_number == 0){
                throw new DivisionByZero();
            }
            res = new IntValue(first_number / second_number);
        }
        return res;
    }

    @Override
    public String toString(){
        return exp1.toString() + " operator " + exp2.toString();
    }

    @Override
    public Expression deepCopy() {
        return new ArithmeticExpr(exp1.deepCopy(), exp2.deepCopy(), operator);
    }

    @Override
    public Type typechecker(MyDictionary<String, Type> typeEnv) throws MyException {
        Type t1, t2;
        t1 = exp1.typechecker(typeEnv);
        t2 = exp2.typechecker(typeEnv);

        if(!t1.equals(new IntType())){
            throw new MyException("first operand is not boolean");
        }
        if(!t2.equals(new IntType())){
            throw new MyException("second operand is not boolean");
        }
        return new IntType();
    }
}
