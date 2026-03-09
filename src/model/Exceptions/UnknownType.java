package model.Exceptions;

public class UnknownType extends MyException{
    public UnknownType(){
        super("Error! This type doesn't exist!");
    }
}
