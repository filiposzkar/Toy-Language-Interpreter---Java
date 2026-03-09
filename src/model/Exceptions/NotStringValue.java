package model.Exceptions;

public class NotStringValue extends MyException{
    public NotStringValue(){
        super("Invalid value! This is not a string!");
    }
}
