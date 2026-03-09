package model.Statements;

import model.ADTs.MyDictionary;
import model.ADTs.MyHeap;
import model.Exceptions.MyException;
import model.Exceptions.NotBooleanType;
import model.Expressions.Expression;
import model.ProgramState.PrgState;
import model.Types.BoolType;
import model.Types.Type;
import model.Values.BooleanValue;
import model.Values.Value;

public class IfStmt implements IStmt {
    private Expression expression;
    private IStmt Then;
    private IStmt Else;

    public IfStmt(Expression expression, IStmt Then, IStmt Else){
        this.expression = expression;
        this.Then = Then;
        this.Else = Else;
    }
    public Expression get_expression(){
        return this.expression;
    }
    public IStmt get_then(){
        return this.Then;
    }
    public IStmt get_else(){
        return this.Else;
    }

    @Override
    public String toString(){
        return "IF(" + expression.toString() + ") THEN("+ Then.toString() + ")ELSE(" + Else.toString() + ")";
    }

    @Override
    public PrgState execute(PrgState state) throws MyException { //throws MyException
        MyDictionary<String, Value> symTbl = state.getSymbolsTable();
        MyHeap heap = state.getHeap();
        Value value_of_expression = expression.eval(symTbl, heap);

        if(!value_of_expression.get_type().equals((new BoolType()))){
            throw new NotBooleanType();
        }
        BooleanValue b = (BooleanValue) value_of_expression;
        if(b.get_value()){ //if b is true
            state.getExeStack().push(Then);
        }
        else{
            state.getExeStack().push(Else);
        }
        return null;
    }

    @Override
    public IStmt deepCopy(){
        return new IfStmt(expression.deepCopy(), Then.deepCopy(), Else.deepCopy());
    }

    @Override
    public MyDictionary<String, Type> typechecker (MyDictionary<String, Type> typeEnv) throws MyException {
        //int a;
        //if (true) {
        //    int b;  // Declared ONLY in the 'Then' branch
        //} else {
        //    // b is not declared here
        //}
        // Can I use 'b' here? No

        // this is why we use copy(), because if we didn't, then in the global typeEnv, it would appear: "b:Int"
        // which is wrong, because later on, the program will think: "Oh, b was defined as an Int", but not for everyone,
        // only for the Then statement; therefore, we copy each branch's typeEnv, but return only the global one (the safe one)

        Type expression_type = expression.typechecker(typeEnv);
        if(expression_type.equals(new BoolType())){
            Then.typechecker(typeEnv.copy());
            Else.typechecker(typeEnv.copy());
            return typeEnv;
        }
        else {
            throw new NotBooleanType();
        }
    }

}
