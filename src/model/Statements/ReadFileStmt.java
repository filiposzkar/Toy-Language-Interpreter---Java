package model.Statements;

import model.ADTs.MyDictionary;
import model.ADTs.MyHeap;
import model.ADTs.MyStack;
import model.Exceptions.*;
import model.Expressions.Expression;
import model.ProgramState.PrgState;
import model.Types.IntType;
import model.Types.StringType;
import model.Types.Type;
import model.Values.IntValue;
import model.Values.StringValue;
import model.Values.Value;

import java.io.BufferedReader;
import java.io.IOException;

//Reads an integer value from the file associated with a variable name and stores that integer in another variable.
public class ReadFileStmt implements IStmt{
    private Expression expression;
    private String variable_name;

    public ReadFileStmt(Expression expression, String variable_name){
        this.expression = expression;
        this.variable_name = variable_name;
    }
    public Expression get_expression(){
        return this.expression;
    }
    public String get_string(){
        return this.variable_name;
    }
    @Override
    public PrgState execute(PrgState state) throws MyException {
        MyStack<IStmt> stack = state.getExeStack();
        MyDictionary<String, Value> symTbl = state.getSymbolsTable();
        MyHeap heap = state.getHeap();
        MyDictionary<StringValue, BufferedReader> fileTable = state.getFileTable();

        //checking if variable_name is defined in the SymTable and if its type is int
        //variable_name will hold the value read from the file
        if(!symTbl.key_exists(variable_name)){
            throw new NonExistentKey();
        }
        Value variable_val = symTbl.get_value(variable_name); //the value of the variable that stores the integer
        if(!(variable_val.get_type() instanceof IntType)){
            throw new NotIntegerType();
        }

        //evaluating expression (the name of the file or the path) to see if is a String value
        Value expression_val = expression.eval(symTbl, heap); //the filename
        if(!(expression_val instanceof StringValue)){
            throw new NotStringValue();
        }

        //using the previous step value we get the BufferedReader object associated in the FileTable.
        StringValue fileName = (StringValue) expression_val;
        if(!(fileTable.key_exists(fileName))){
            throw new NonExistentKey();
        }
        BufferedReader br = fileTable.get_value(fileName);

        //Reads a line from the file using readLine method of the BufferedReader.
        try{
            String line = br.readLine();
            IntValue new_value;
            if(line == null){
                new_value = (IntValue) symTbl.get_value(variable_name).get_type().default_value(); //If line is null creates a zero int value.
            }
            else {
                new_value = new IntValue(Integer.parseInt(line)); //Otherwise translate the returned String into an int value (using Integer.parseInt(String)).
            }
            symTbl.put(variable_name, new_value);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return null;
    }
    @Override
    public String toString(){
        return expression.toString() + "," + variable_name.toString();
    }
    @Override
    public IStmt deepCopy(){
        return new ReadFileStmt(expression.deepCopy(), variable_name);
    }
    @Override
    public MyDictionary<String, Type> typechecker (MyDictionary<String, Type> typeEnv) throws MyException {
        if(!typeEnv.key_exists(variable_name)){
            throw new NonExistentKey();
        }

        //checking the expression (file identifier) -> has to be string
        Type expression_type = expression.typechecker(typeEnv);
        if(!expression_type.equals(new StringType())){
            throw new NotStringType();
        }

        // checking the type of the read value from the file -> has to be integer
        Type variable_type = typeEnv.get_value(variable_name);
        if(!variable_type.equals(new IntType())){
            throw new NotIntegerType();
        }

        return typeEnv;
    }
}
