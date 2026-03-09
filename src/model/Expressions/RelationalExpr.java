package model.Expressions;

import model.ADTs.MyDictionary;
import model.ADTs.MyHeap;
import model.Exceptions.InvalidOperator;
import model.Exceptions.MyException;
import model.Exceptions.NotIntExpression;
import model.Exceptions.NotIntValue;
import model.Types.BoolType;
import model.Types.IntType;
import model.Types.Type;
import model.Values.BooleanValue;
import model.Values.IntValue;
import model.Values.Value;

public class RelationalExpr implements Expression {
    private Expression exp1;
    private Expression exp2;
    private String operator;

    public RelationalExpr(Expression exp1, Expression exp2, String operator) {
        this.exp1 = exp1;
        this.exp2 = exp2;
        this.operator = operator;
    }

    @Override
    public Value eval(MyDictionary<String, Value> symTbl, MyHeap heap) throws MyException {
        Value v1 = exp1.eval(symTbl, heap);
        Value v2 = exp2.eval(symTbl, heap);

        if(!(v1 instanceof IntValue)){
            throw new NotIntExpression();
        }
        if(!(v2 instanceof IntValue)){
            throw new NotIntExpression();
        }

        int number1 = ((IntValue) v1).get_value();
        int number2 = ((IntValue) v2).get_value();
        boolean result;

        if(operator == "<"){
            result = number1 < number2;
        }
        else if(operator == ">"){
            result = number1 > number2;
        }
        else if(operator == "<="){
            result = number1 <= number2;
        }
        else if(operator == ">="){
            result = number1 >= number2;
        }
        else if(operator == "=="){
            result = number1 == number2;
        }
        else if(operator == "!="){
            result = number1 != number2;
        }
        else {
            throw new InvalidOperator();
        }
        return new BooleanValue(result);
    }

    @Override
    public String toString(){
        return this.exp1.toString() + " " + this.operator.toString() + " " + this.exp2.toString();
    }

    @Override
    public Expression deepCopy(){
        return new RelationalExpr(exp1.deepCopy(), exp2.deepCopy(), operator);
    }

    @Override
    public Type typechecker(MyDictionary<String, Type> typeEnv) throws MyException {
        Type t1, t2;
        t1 = exp1.typechecker(typeEnv);
        t2 = exp2.typechecker(typeEnv);

        if(!t1.equals(new IntType())){
            throw new MyException("first operand is not integer");
        }
        if(!t2.equals(new IntType())){
            throw new MyException("second operand is not integer");
        }
        return new BoolType();
    }
}
