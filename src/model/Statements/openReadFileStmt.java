package model.Statements;

import model.ADTs.MyDictionary;
import model.ADTs.MyHeap;
import model.ADTs.MyStack;
import model.Exceptions.*;
import model.Expressions.Expression;
import model.ProgramState.PrgState;
import model.Types.BoolType;
import model.Types.StringType;
import model.Types.Type;
import model.Values.StringValue;
import model.Values.Value;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

//It opens a file and adds it to the FileTable so that other statements can later read from it.
public class openReadFileStmt implements IStmt{
    private Expression expression;

    public openReadFileStmt(Expression expression){
        this.expression = expression;
    }
    public Expression get_expression(){
        return this.expression;
    }
    @Override
    public PrgState execute (PrgState state) throws MyException {
        MyStack<IStmt> stack = state.getExeStack();
        MyDictionary<String, Value> symTbl = state.getSymbolsTable();
        MyHeap heap = state.getHeap();
        MyDictionary<StringValue, BufferedReader> fileTable = state.getFileTable();
        //don't need to pop the statement yourself, the oneStep() function from the Controller does that

        //checking if the type of the expression (the file name) is a StringType
        Value val = expression.eval(symTbl, heap); //eval returns a Value object
        if(!(val.get_type() instanceof StringType)) {
            throw new NotStringType();
        }
        //extracting the actual file name and checking if the StringValue is not already a key in the FileTable dictionary
        StringValue fileName_value = (StringValue) val;
        String fileName = fileName_value.get_value();
        if(symTbl.key_exists(fileName)){
            throw new NotUniqueKey();
        }
        try{
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            fileTable.put(fileName_value, br);
        }
        catch (IOException e){
            throw new NonExistentFile();
        }

        return null;
    }
    @Override
    public String toString(){
        return expression.toString();
    }
    @Override
    public IStmt deepCopy(){
        return new openReadFileStmt(expression.deepCopy());
    }
    @Override
    public MyDictionary<String, Type> typechecker (MyDictionary<String, Type> typeEnv) throws MyException {
        Type expression_type = expression.typechecker(typeEnv);
        if(expression_type.equals(new StringType())){
            return typeEnv;
        }
        else{
            throw new NotStringType();
        }
    }

}
