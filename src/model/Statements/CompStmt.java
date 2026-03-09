package model.Statements;

import model.ADTs.MyDictionary;
import model.ADTs.MyStack;
import model.Exceptions.MyException;
import model.ProgramState.PrgState;
import model.Types.Type;

public class CompStmt implements IStmt{
    private IStmt first;
    private IStmt second;

    public CompStmt(IStmt first, IStmt second){
        this.first = first;
        this.second = second;
    }
    public IStmt get_first() {
        return this.first;
    }
    public IStmt get_second(){
        return this.second;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException { //throws MyException
        MyStack<IStmt> stack = state.getExeStack();
        stack.push(second);
        stack.push(first);
        return null;
    }

    @Override
    public String toString(){
        return "(" + first.toString() + ";" + second.toString() + ")";
    }

    @Override
    public IStmt deepCopy(){
        return new CompStmt(first.deepCopy(), second.deepCopy());
    }

    @Override
    public MyDictionary<String, Type> typechecker(MyDictionary<String, Type> typeEnv) throws MyException {
        // we call the type checker twice, because we need to make sure the state is constantly updated
        // if in the first statement we declare and assign a value to a variable
        // and then in the second statement we print it, the typeEnv needs to constantly be updated

        // the first statement might change the environment needed by the second
        // ex: Stmt1 -> int a;  VarDeclStmt first runs its typechecker; the check succeeds, and it returns a new typeEnv1
        //     Stmt2 -> a = 5;  AssignStmt needs to know the type of a, so it calls the typechecker using typeEnv1, succeeds and the returns typeEnv2

        MyDictionary<String, Type> typeEnv1 = first.typechecker(typeEnv);
        MyDictionary<String, Type> typeEnv2 = second.typechecker(typeEnv1);
        return typeEnv2;
    }
}
