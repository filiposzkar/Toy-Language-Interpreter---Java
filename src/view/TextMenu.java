package view;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class TextMenu {
    private Map<String, Command> commands;
    public TextMenu() {
        this.commands = new HashMap<>();
    }
    public void add_command(Command c){
        commands.put(c.get_key(), c);
    }
    private void print_menu(){
        for(Command com : commands.values()){
            String line = String.format("%4s : %s", com.get_key(), com.get_description());
            System.out.println(line);
        }
    }
    public void show(){
        Scanner scanner = new Scanner(System.in);
        while(true){
            print_menu();
            System.out.printf("Input the option: ");
            String key = scanner.nextLine();
            Command com = commands.get(key);
            if(com == null){
                System.out.println("Invalid option!");
                continue;
            }
            com.execute();
        }
    }
}
