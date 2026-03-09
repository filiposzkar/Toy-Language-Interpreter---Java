package model.Statements;

import model.ADTs.MyDictionary;
import model.Exceptions.MyException;
import model.Expressions.Expression;
import model.ProgramState.PrgState;
import model.Types.Type;
import model.Values.Value;

public class PrintStmt implements IStmt{
    private Expression exp;

    public PrintStmt(Expression exp){
        this.exp = exp;
    }

    @Override
    public String toString(){
        return "print(" + exp.toString() + ")";
    }

    @Override
    public PrgState execute(PrgState state) throws MyException { //throws MyException
        Value val = exp.eval(state.getSymbolsTable(), state.getHeap());
        state.getOutputsList().add(val);
        return null;
    }

    @Override
    public IStmt deepCopy(){
        return new PrintStmt(exp.deepCopy());
    }

    @Override
    public MyDictionary<String, Type> typechecker (MyDictionary<String, Type> typeEnv) throws MyException {
        exp.typechecker(typeEnv);
        return typeEnv;
    }
}
