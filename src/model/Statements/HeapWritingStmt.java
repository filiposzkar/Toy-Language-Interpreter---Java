package model.Statements;

import model.ADTs.MyDictionary;
import model.ADTs.MyHeap;
import model.Exceptions.*;
import model.Expressions.Expression;
import model.ProgramState.PrgState;
import model.Types.RefType;
import model.Types.Type;
import model.Values.RefValue;
import model.Values.Value;

public class HeapWritingStmt implements IStmt {
    private String variable_name;
    private Expression expression;

    public HeapWritingStmt(String variable_name, Expression expression){
        this.variable_name = variable_name;
        this.expression = expression;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        MyDictionary<String, Value> symTbl = state.getSymbolsTable();
        MyHeap heap = state.getHeap();

        // first we check if var_name is a variable defined in SymTable
        if(!symTbl.key_exists(variable_name)){
            throw new NonExistentKey();
        }
        Value variable_value = symTbl.get_value(variable_name);

        // if its type is a Ref type
        Value varValue = symTbl.get_value(variable_name);
        if (!(varValue instanceof RefValue refValue)) {
            throw new NotReferenceType();
        }

        // if the address from the RefValue associated in SymTable is a key in Heap
        int address = refValue.get_address();
        if(!heap.address_exists(address)){
            throw new NonExistentAddressHeap();
        }

        // Second the expression is evaluated
        Value evaluated_expr = expression.eval(symTbl, heap);
        if(!(evaluated_expr.get_type().equals(refValue.get_locationType()))) {
            throw new DifferentTypes();
        }

        // update heap
        heap.update(address, evaluated_expr);
        return null;
    }

    @Override
    public String toString() {
        return "(" + this.variable_name + "," + this.expression + ")";
    }

    @Override
    public IStmt deepCopy() {
        return new HeapWritingStmt(variable_name, expression.deepCopy());
    }

    @Override
    public MyDictionary<String, Type> typechecker (MyDictionary<String, Type> typeEnv) throws MyException {
        // we first check if the variable is defined and is a RefType
        if(!typeEnv.key_exists(variable_name)){
            throw new NonExistentKey();
        }
        Type variable_type = typeEnv.get_value(variable_name);
        if(!(variable_type instanceof RefType)){
            throw new NonReferenceType();
        }

        // determining the inner type (getting the value stored on the heap (ex: IntType from RefType(IntType))
        Type location_type = ((RefType) variable_type).get_inner();
        // checking the expression's type
        Type expression_type = expression.typechecker(typeEnv);
        // comparing the types
        if(location_type.equals(expression_type)){
            return typeEnv;
        }
        else{
            throw new MyException("The inner value and expression don't have the same type!");
        }

    }
}
