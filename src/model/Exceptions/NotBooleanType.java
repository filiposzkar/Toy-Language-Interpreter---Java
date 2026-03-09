package model.Exceptions;

public class NotBooleanType extends MyException{
    public NotBooleanType(){
        super("Invalid type! This is not a boolean!");
    }
}
