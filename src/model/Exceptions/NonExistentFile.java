package model.Exceptions;

public class NonExistentFile extends MyException{
    public NonExistentFile(){
        super("Error! This file wasn't found in the FileTable!");
    }
}
