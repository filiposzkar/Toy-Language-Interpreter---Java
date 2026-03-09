package model.Expressions;
import model.ADTs.MyDictionary;
import model.ADTs.MyHeap;
import model.Exceptions.MyException;
import model.Types.Type;
import model.Values.Value;

//this class creates objects of type ValueExpression, that represent fixed values in the program: "2", "true" etc.
//ex: v = 2; -> 2 is represented by: new ValueExpression(new IntValue(2));
public class ValueExpr implements Expression{
      private Value val;

      public ValueExpr(Value val){
          this.val = val;
      }
      public Value get_value(){
          return this.val;
      }

      @Override
      public Value eval(MyDictionary<String, Value> symTbl, MyHeap heap) throws MyException { //it simply returns IntValue(2), there is nothing to really evaluate
          return val;
      }
      @Override
      public String toString(){
          return val.toString();
      }
      @Override
      public Expression deepCopy() {
          return new ValueExpr(val);
      }
      @Override
      public Type typechecker(MyDictionary<String, Type> typeEnv) throws MyException {
          return val.get_type();
      }

}
