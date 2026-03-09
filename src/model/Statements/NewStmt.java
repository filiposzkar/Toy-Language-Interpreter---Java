package model.Statements;

import model.ADTs.MyDictionary;
import model.ADTs.MyHeap;
import model.Exceptions.DifferentTypes;
import model.Exceptions.MyException;
import model.Exceptions.NonExistentKey;
import model.Exceptions.NotReferenceType;
import model.Expressions.Expression;
import model.ProgramState.PrgState;
import model.Types.RefType;
import model.Types.Type;
import model.Values.RefValue;
import model.Values.Value;

public class NewStmt implements IStmt {
    private String variable_name;
    private Expression expression;

    public NewStmt(String variable_name, Expression expression){
        this.variable_name = variable_name;
        this.expression = expression;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        MyDictionary<String, Value> symTbl = state.getSymbolsTable();
        MyHeap heap = state.getHeap();

        // check whether var_name is a variable in SymTable
        if(!symTbl.key_exists(variable_name)) {
            throw new NonExistentKey();
        }
        Value variable_value = symTbl.get_value(variable_name);

        // check var_name has RefType
        if (!(variable_value instanceof RefValue refValue)) {
            throw new NotReferenceType();
        }

        // Evaluate expression + Check type match: expression type == location type of the RefValue
        // why we do this:
        // Ref int v;
        // new(v, true); -> wrong -> it should be new (v, int); so that's why we need to check the types

        Value value_expression = expression.eval(symTbl, heap);
        if (!value_expression.get_type().equals(refValue.get_locationType())) {
            throw new DifferentTypes();
        }

        // Allocate in heap
        int address = heap.allocate(value_expression);

        // Update variable var_name to point to the new address
        symTbl.put(variable_name, new RefValue(address, refValue.get_locationType()));

        return null;
    }

    @Override
    public String toString(){
        return "(" + this.variable_name + "," + this.expression + ")";
    }

    @Override
    public IStmt deepCopy() {
        return new NewStmt(variable_name, expression.deepCopy());
    }

    @Override
    public MyDictionary<String, Type> typechecker (MyDictionary<String, Type> typeEnv) throws MyException {
        Type variable_type = typeEnv.get_value(variable_name);
        Type expression_type = expression.typechecker(typeEnv);
        if(variable_type.equals(new RefType(expression_type))){
            return typeEnv;
        }
        else{
            throw new MyException("NEW stmt: right hand side and left hand side have different types ");
        }
    }
}
