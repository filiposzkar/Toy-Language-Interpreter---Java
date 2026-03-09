package model.Exceptions;

public class NonExistentKey extends MyException{
    public NonExistentKey(){
        super("Error! This key was not found in the table!");
    }
}
