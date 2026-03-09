package model.Statements;

import model.ADTs.MyDictionary;
import model.ADTs.MyHeap;
import model.ADTs.MyStack;
import model.Exceptions.MyException;
import model.Exceptions.NonExistentKey;
import model.Exceptions.NotStringType;
import model.Exceptions.NotStringValue;
import model.Expressions.Expression;
import model.ProgramState.PrgState;
import model.Types.StringType;
import model.Types.Type;
import model.Values.StringValue;
import model.Values.Value;

import java.io.BufferedReader;
import java.io.IOException;

//Closes an open file and removes it from the file table.
public class closeReadFileStmt implements IStmt{
    private Expression expression;
    public closeReadFileStmt(Expression expression){
        this.expression = expression;
    }
    public Expression get_expression(){
        return this.expression;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        MyStack<IStmt> stack = state.getExeStack();
        MyDictionary<String, Value> symTbl = state.getSymbolsTable();
        MyHeap heap = state.getHeap();
        MyDictionary<StringValue, BufferedReader> fileTable = state.getFileTable();

        //evaluate exp (file name) to a value that must be a string
        Value val = expression.eval(symTbl, heap);
        if(!(val instanceof StringValue)){
            throw new NotStringValue();
        }
        // we need to make sure that the file is first of all open (checking if it appears in the file table)
        StringValue fileName = (StringValue) val;
        if(!(fileTable.key_exists(fileName))){
            throw new NonExistentKey();
        }
        BufferedReader br = fileTable.get_value(fileName);
        try {
            br.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        fileTable.remove(fileName);
        return null;
    }

    @Override
    public String toString(){
        return expression.toString();
    }

    @Override
    public IStmt deepCopy(){
        return new closeReadFileStmt(expression.deepCopy());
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
