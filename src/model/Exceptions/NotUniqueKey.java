package model.Exceptions;

public class NotUniqueKey extends MyException{
    public NotUniqueKey(){
        super("Error! This key already belongs to another value in the symbols table!");
    }
}
