package model.Statements;

import model.ADTs.MyDictionary;
import model.ADTs.MyHeap;
import model.ADTs.MyStack;
import model.Exceptions.MyException;
import model.Exceptions.NotBooleanType;
import model.Exceptions.NotBooleanValue;
import model.Expressions.Expression;
import model.ProgramState.PrgState;
import model.Types.BoolType;
import model.Types.Type;
import model.Values.BooleanValue;
import model.Values.Value;

import java.util.Map;

public class WhileStmt implements IStmt {
    private Expression condition;
    private IStmt body;

    public WhileStmt(Expression condition, IStmt body){
        this.condition = condition;
        this.body = body;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        MyStack<IStmt> stack = state.getExeStack();
        MyDictionary<String, Value> symTable = state.getSymbolsTable();
        MyHeap heap = state.getHeap();

        // evaluating the condition
        Value evaluated_condition = condition.eval(symTable, heap);

        // check if is a boolean
        if(!(evaluated_condition instanceof BooleanValue)){
            throw new NotBooleanValue();
        }

        BooleanValue bool_condition = (BooleanValue) evaluated_condition;
        if(bool_condition.get_value()){
            // if condition is true -> execute the body and push the while statement again on the ExeStack
            stack.push(this); // pushing the same while statement on the stack for the next iteration
            stack.push(body);    // pushing the body to execute now
        }
        return null;
    }

    @Override
    public String toString() {
        return "while(" + condition.toString() + ")" + body.toString();
    }

    @Override
    public IStmt deepCopy() {
        return new WhileStmt(condition.deepCopy(), body.deepCopy());
    }

    @Override
    public MyDictionary<String, Type> typechecker (MyDictionary<String, Type> typeEnv) throws MyException {
        //int x;
        //while (x < 10) {
            //int y;  // Declared ONLY inside the loop
        //}
        // Can I use 'y' here? No.

        // like in the IfStmt, if we didn't use copy(), then the program would think that y can be used later on as well, but it cannot
        // because it was declared in the while

        Type condition_type = condition.typechecker(typeEnv);
        if((condition_type.equals(new BoolType()))){
            body.typechecker(typeEnv.copy());
            return typeEnv;
        }
        else{
            throw new NotBooleanType();
        }
    }
}
