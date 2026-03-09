package model.Exceptions;

public class EmptyStack extends MyException{
    public EmptyStack(){
        super("Error! The stack is empty!");
    }
}
