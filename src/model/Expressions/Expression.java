package model.Expressions;

import model.ADTs.MyDictionary;
import model.ADTs.MyHeap;
import model.Exceptions.MyException;
import model.Types.Type;
import model.Values.Value;

public interface Expression {
    Value eval(MyDictionary<String, Value> symTbl, MyHeap heap) throws MyException; //throws exception
    String toString();
    Expression deepCopy();
    //we need the table of symbols as parameter because we need to know the current state of our variables when evaluating expressions
    Type typechecker(MyDictionary<String, Type> typeEnv) throws MyException;
}
