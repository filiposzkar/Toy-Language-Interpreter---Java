package model.ADTs;

import model.Exceptions.MyException;

import java.util.List;

public interface IStack<T> {
    void push(T v);
    T pop() throws MyException;
    T top() throws MyException;
    boolean is_empty();
    String toString();
    int get_size();
    List<T> get_content();
}
