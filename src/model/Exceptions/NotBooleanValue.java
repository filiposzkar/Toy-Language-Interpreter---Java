package model.Exceptions;

public class NotBooleanValue extends MyException{
    public NotBooleanValue(){
        super("Invalid value! This is not a boolean!");
    }
}
