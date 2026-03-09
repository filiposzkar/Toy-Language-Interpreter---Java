package model.Exceptions;

public class NotIntValue extends MyException{
    public NotIntValue(){
        super("Invalid value! This is not an int!");
    }
}
