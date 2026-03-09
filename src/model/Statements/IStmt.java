package model.Statements;
import model.ADTs.MyDictionary;
import model.Exceptions.MyException;
import model.ProgramState.PrgState;
import model.Types.Type;

public interface IStmt {
    PrgState execute(PrgState state) throws MyException; //throws exception (don't really know why)
    String toString();
    IStmt deepCopy();
    MyDictionary<String, Type> typechecker(MyDictionary<String, Type> typeEnv) throws MyException;
}
