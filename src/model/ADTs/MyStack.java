package model.ADTs;

import model.Exceptions.EmptyStack;
import model.Exceptions.MyException;

import java.util.ArrayList;
import java.util.List;

public class MyStack<T> implements IStack<T> {
    private java.util.Stack<T> stack = new java.util.Stack<>();

    @Override
    public void push(T v){
        stack.push(v);
    }
    @Override
    public T pop() throws MyException {
        if(stack.empty()){
            throw new EmptyStack();
        }
        return stack.pop();
    }
    @Override
    public T top() throws MyException {
        if(stack.empty()){
            throw new EmptyStack();
        }
        return stack.peek();
    }
    @Override
    public boolean is_empty(){
        if(stack.empty()){
            return true;
        }
        return false;
    }
    @Override
    public String toString(){
        return stack.toString();
    }
    @Override
    public int get_size(){
        return stack.size();
    }
    @Override
    public List<T> get_content(){
        return new ArrayList<>(stack); //returns a copy of the state
    }
}
