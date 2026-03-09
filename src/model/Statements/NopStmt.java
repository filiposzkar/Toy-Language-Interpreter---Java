package model.Statements;

import model.ADTs.MyDictionary;
import model.Exceptions.MyException;
import model.ProgramState.PrgState;
import model.Types.Type;

public class NopStmt implements IStmt{ //do nothing statement (in case you want nothing to happen, like when an else misses after an if)
    @Override
    public String toString(){
        return "nop";
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        return null;
    }

    @Override
    public IStmt deepCopy(){
        return new NopStmt();
    }

    @Override
    public MyDictionary<String, Type> typechecker (MyDictionary<String, Type> typeEnv) throws MyException {
        return typeEnv;
    }
}
