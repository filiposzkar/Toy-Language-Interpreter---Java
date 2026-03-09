package model.Exceptions;

public class NotStringType extends MyException{
    public NotStringType(){
        super("Invalid type! This is not a string!");
    }
}
