package model.Exceptions;

public class MyException extends Exception{
    public MyException(String message){
        super(message); //calls the internal constructor from the class Exception
        //this line will set the string field from the Exception constructor with the value of the message
        //ex: throw new MyException("Something went wrong");
        // MyException(String message) will be called with message = "Something went wrong"
        // super(message) will call the constructor Exception(message)
        // and the parent class (Exception) will set its message to "Something went wrong"

        //we cannot use "return message", because this would return a String object, not an Exception object

    }
}
