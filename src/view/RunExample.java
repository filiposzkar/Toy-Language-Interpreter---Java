package view;

import controller.Controller;
import model.Exceptions.MyException;

public class RunExample extends Command {
    private Controller controller;
    public RunExample(String key, String description, Controller controller){
        super(key, description);
        this.controller = controller;
    }
    @Override
    public void execute(){
        try{
            controller.all_steps_for_all_programs();
        } catch (MyException e) {
            throw new RuntimeException(e);
        }
    }
}
