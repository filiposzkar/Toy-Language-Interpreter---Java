package model.Statements;
import model.ADTs.MyDictionary;
import model.Exceptions.MyException;
import model.Exceptions.NotUniqueKey;
import model.Exceptions.UnknownType;
import model.ProgramState.PrgState;
import model.Types.*;
import model.Values.BooleanValue;
import model.Values.IntValue;
import model.Values.Value;

public class VariableDeclStmt implements IStmt{
    private String name;
    private Type type;

    public VariableDeclStmt(String name, Type type){
        this.name = name;
        this.type = type;
    }
    public String get_name(){
        return this.name;
    }
    public Type get_type(){
        return this.type;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        MyDictionary<String, Value> symTbl = state.getSymbolsTable();
        if(symTbl.key_exists(name)){
            throw new NotUniqueKey();
        }
        // we now just need to check all posibilities of the type options, in order to know what initial value we will put
        // for our new variable
        if(type.equals(new IntType())){ // if the type is int, put initial value corresponding to the key as 0
            symTbl.update(name, type.default_value());
        }
        else if(type.equals(new BoolType())){ // if the type is bool, we set the default value to false
            symTbl.update(name, type.default_value());
        }
        else if(type.equals(new StringType())){ // if the type is string
            symTbl.update(name, type.default_value());
        }
        else if(type instanceof RefType){ // if the type is Ref
            symTbl.update(name, type.default_value());
        }
        else{
            throw new UnknownType();
        }
        return null;
    }

    @Override
    public String toString(){
        return type.toString() + name;
    }

    @Override
    public IStmt deepCopy(){
        return new VariableDeclStmt(name, type);
    }

    @Override
    public MyDictionary<String, Type> typechecker (MyDictionary<String, Type> typeEnv) throws MyException {
        typeEnv.put(name, type);
        return typeEnv;
    }

}
