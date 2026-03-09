package model.Expressions;

import model.ADTs.MyDictionary;
import model.ADTs.MyHeap;
import model.Exceptions.MyException;
import model.Exceptions.NonExistentAddressHeap;
import model.Exceptions.NotReferenceType;
import model.Exceptions.NotReferenceValue;
import model.ProgramState.PrgState;
import model.Types.RefType;
import model.Types.Type;
import model.Values.RefValue;
import model.Values.Value;

import java.sql.Ref;

public class HeapReadingExpression implements Expression {
     private Expression expression;

     public HeapReadingExpression(Expression expression){
         this.expression = expression;
     }

     @Override
     public Value eval (MyDictionary<String, Value> symTbl, MyHeap heap) throws MyException {
         // the expression must be evaluated to a RefValue.
         Value val = expression.eval(symTbl, heap);
         if(!(val instanceof RefValue refValue)) {
             throw new NotReferenceValue();
         }

         // get the address from the RefValue
         int address = refValue.get_address();
         if(!heap.address_exists(address)){
            throw new NonExistentAddressHeap();
         }

         return heap.get_value(address);
     }

     @Override
     public String toString() {
         return this.expression.toString();
     }

     @Override
     public Expression deepCopy() {
         return new HeapReadingExpression(expression);
     }

     @Override
     public Type typechecker(MyDictionary<String, Type> typeEnv) throws MyException {
         Type t = expression.typechecker(typeEnv);
         if(t instanceof RefType){
             RefType reft = (RefType) t;
             return reft.get_inner();
         }
         else{
             throw new NotReferenceType();
         }
     }


}
