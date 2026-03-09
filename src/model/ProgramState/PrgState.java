package model.ProgramState;
import model.ADTs.MyDictionary;
import model.ADTs.MyHeap;
import model.ADTs.MyList;
import model.ADTs.MyStack;
import model.Exceptions.EmptyStack;
import model.Exceptions.MyException;
import model.Statements.ForkStmt;
import model.Statements.IStmt;
import model.Values.StringValue;
import model.Values.Value;

import java.io.BufferedReader;

public class PrgState {
    private MyStack<IStmt> exeStack;
    private MyDictionary<String, Value> symbolsTable;
    private MyList<Value> outputsList;
    private MyDictionary<StringValue, BufferedReader> fileTable;
    private MyHeap heap;
    private IStmt originalProgram; //if we don't put the program, then the stack would be empty at the moment of execution
    private static int IDcounter = 0; // it needs to be static, otherwise IDcounter would always start from 0, and every thread would have the same ID
    private final int ID; // we use final, because we want to ensure that the ID of a thread will never get changed, to avoid the danger of modifying it, and multiple threads having the same ID


    private static synchronized int getNewID() {
        IDcounter++;
        return IDcounter;
    }
    public static synchronized void resetID() {
        IDcounter = 0;
    }

    public PrgState(MyStack<IStmt> exeStack, MyDictionary<String, Value> symbolsTable, MyList<Value> outputsList, MyDictionary<StringValue, BufferedReader> fileTable, MyHeap heap, IStmt originalProgram) {
        this.exeStack = exeStack;
        this.symbolsTable = symbolsTable;
        this.outputsList = outputsList;
        this.fileTable = fileTable;
        this.heap = heap;
        this.originalProgram = originalProgram.deepCopy(); //recreate the entire original prg
        this.ID = getNewID();

        exeStack.push(originalProgram);
    }

    // Add this to PrgState.java
    public PrgState(MyStack<IStmt> exeStack, MyDictionary<String, Value> symbolsTable,
                    MyList<Value> outputsList, MyDictionary<StringValue, BufferedReader> fileTable,
                    MyHeap heap) {
        this.exeStack = exeStack;
        this.symbolsTable = symbolsTable;
        this.outputsList = outputsList;
        this.fileTable = fileTable;
        this.heap = heap;
        this.ID = getNewID();
    }

    public MyStack<IStmt> getExeStack() {
        return exeStack;
    }
    public MyDictionary<String, Value> getSymbolsTable(){
        return symbolsTable;
    }
    public MyList<Value> getOutputsList(){
        return outputsList;
    }
    public MyDictionary<StringValue, BufferedReader> getFileTable(){
        return fileTable;
    }
    public IStmt get_original_program() { return this.originalProgram; }
    public MyHeap getHeap() {return heap;}
    public IStmt getFirstProgram(){
        return originalProgram;
    }
    public int getID() {return ID; }
    public String toString(){
        return   "ID: " + ID + "Execution Stack: " + exeStack.toString() + "\n" + "Symbols Table: " + symbolsTable.toString() + "\n" + "Outputs List: " + outputsList.toString() + "\n" + "File Table" + fileTable.toString() + "\n" + "Heap" + heap.toString() + "\n";
    }
    public Boolean isNotCompleted(){ // returns true when the exeStack is not empty and false otherwise
        if(!exeStack.is_empty()){
            return true;
        }
        else{
            return false;
        }
    }
    // we moved one_step() to the PrgState because we want each program/thread to take care of its own execution, not the Controller
    // the Controller had too much to take care of

    public PrgState one_step() throws MyException { //executes the statement from the top of the exeStack
        if(exeStack.is_empty()){
            throw new EmptyStack();
        }
        IStmt current_statement = exeStack.pop();
        PrgState newPrgState = current_statement.execute(this);

        // 4. Return the new thread (or null)
        return newPrgState;
    }

}
