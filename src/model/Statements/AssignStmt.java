package model.Statements;

import model.ADTs.MyDictionary;
import model.ADTs.MyHeap;
import model.Exceptions.DifferentTypes;
import model.Exceptions.MyException;
import model.Exceptions.NonExistentKey;
import model.Expressions.Expression;
import model.ProgramState.PrgState;
import model.Types.Type;
import model.Values.Value;

public class AssignStmt implements IStmt{
    private String id;
    private Expression exp;

    public AssignStmt(String id, Expression exp){
        this.id = id;
        this.exp = exp;
    }
    public String get_id(){
        return this.id;
    }
    public Expression get_expression(){
        return this.exp;
    }
    @Override
    public PrgState execute(PrgState state) throws MyException {
        MyDictionary<String, Value> symTbl = state.getSymbolsTable();
        MyHeap heap = state.getHeap();
        if(!symTbl.key_exists(id)){
            throw new NonExistentKey();
        }
        Value val = exp.eval(symTbl, heap);
        Value oldValue = symTbl.get_value(id);
        if(!oldValue.get_type().equals(val.get_type())){
            throw new DifferentTypes();
        }
        symTbl.update(id, val);
        return null; //signals the controller that the current thread continues and no new threads were created
    }

    @Override
    public String toString(){
        return id + "=" + exp.toString();
    }

    @Override
    public IStmt deepCopy(){
        return new AssignStmt(id, exp.deepCopy());
    }

    @Override
    public MyDictionary<String,Type> typechecker (MyDictionary<String,Type> typeEnv) throws MyException {
        Type variable_type = typeEnv.get_value(id);
        Type expression_type = exp.typechecker(typeEnv);

        if(variable_type.equals(expression_type)){
            return typeEnv;
        }
        else{
            throw new MyException("Assignment: right hand side and left hand side have different types");
        }
    }
}
