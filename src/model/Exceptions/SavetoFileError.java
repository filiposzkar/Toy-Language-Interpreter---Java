package model.Exceptions;

public class SavetoFileError extends MyException {
    public SavetoFileError() {
        super("Error! Failed saving to file!");
    }
}
