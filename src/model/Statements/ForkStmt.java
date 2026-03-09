package model.Statements;

import model.ADTs.MyDictionary;
import model.ADTs.MyStack;
import model.Exceptions.MyException;
import model.ProgramState.PrgState;
import model.Types.Type;
import model.Values.Value;

public class ForkStmt implements IStmt {
    private final IStmt innerStatement;
    public ForkStmt(IStmt innerStatement){
        this.innerStatement = innerStatement;
    }

    @Override
    public PrgState execute(PrgState parentState) throws MyException {
        // the child thread will have an ExeStack of its own and a deepCopy of the SymTable
        // the OutputList, Heap and FileTable will be shared with the parent thread
        MyStack<IStmt> childExeStack = new MyStack<>();
        childExeStack.push(this.innerStatement);
        MyDictionary<String, Value> childSymTable = parentState.getSymbolsTable().copy();
        PrgState childState = new PrgState(
                childExeStack,
                childSymTable,
                parentState.getOutputsList(),
                parentState.getFileTable(),
                parentState.getHeap()
                //parentState.get_original_program()
        );
        return childState;
    }

    @Override
    public String toString() {
        return this.innerStatement.toString();
    }

    @Override
    public IStmt deepCopy() {
        return this.innerStatement.deepCopy();
    }

    @Override
    public MyDictionary<String, Type> typechecker(MyDictionary<String, Type> typeEnv) throws MyException {
        // its the same case as with the WhileStmt or IfStmt -> we need to copy the environment, because we dont want variable declarations from the child to interfere with the parent's code
        // example:
        // Parent Thread
        //int a;
        //a = 10;
        //fork (
        //    // Child Thread starts here
        //    int b; // Declaration inside the fork block
        //    b = 5;
        //    // ...
        //);
        // Parent Thread continues here
        // Can the parent thread use 'b'? NO
        innerStatement.typechecker(typeEnv.copy());
        return typeEnv;
    }



}
