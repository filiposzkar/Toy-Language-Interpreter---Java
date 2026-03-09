package model.Exceptions;

public class NonExistentAddressHeap extends MyException {
    public NonExistentAddressHeap(){
        super("Error! This key was not found in the heap!");
    }
}
