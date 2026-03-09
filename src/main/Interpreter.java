package main;

import controller.Controller;
import model.ADTs.MyDictionary;
import model.ADTs.MyHeap;
import model.ADTs.MyList;
import model.ADTs.MyStack;
import model.Exceptions.MyException;
import model.Expressions.ArithmeticExpr;
import model.Expressions.HeapReadingExpression;
import model.Expressions.ValueExpr;
import model.Expressions.VariableExpr;
import model.ProgramState.PrgState;
import model.Statements.*;
import model.Types.*;
import model.Values.BooleanValue;
import model.Values.IntValue;
import model.Values.StringValue;
import repository.IRepository;
import repository.Repository;
import view.ExitCommand;
import view.RunExample;
import view.TextMenu;

//import javafx.application.Application;

public class Interpreter {
    public static void main(String[] args) {
        // 1)
        //int v; v = 2; Print(v)
        IStmt ex1 = new CompStmt(new VariableDeclStmt("v", new IntType()),
                new CompStmt(
                        new AssignStmt("v", new ValueExpr(new IntValue(2))),
                        new PrintStmt(new VariableExpr("v"))
                )
        );
        PrgState program1 = new PrgState(
                new MyStack<>(),
                new MyDictionary<>(),
                new MyList<>(),
                new MyDictionary<>(),
                new MyHeap(),
                ex1
        );
        IRepository repo1 = new Repository(program1,"D:\\Facultate\\Anul 2\\Semestrul 3\\AMP\\Assignments\\A2\\log.txt");
        Controller ctr1 = new Controller(repo1, true);


        // 2)
        //int a; int b; a = 2+3*5; b = a+1; Print(b)
        IStmt ex2 =
                new CompStmt(
                        new VariableDeclStmt("a", new IntType()),
                        new CompStmt(
                                new VariableDeclStmt("b", new IntType()),
                                new CompStmt(
                                        new AssignStmt(
                                                "a",
                                                new ArithmeticExpr(

                                                        new ValueExpr(new IntValue(2)),
                                                        new ArithmeticExpr(
                                                                new ValueExpr(new IntValue(3)),
                                                                new ValueExpr(new IntValue(5)),
                                                                3// '*' operator

                                                        ),
                                                        1 // '+' operator
                                                )
                                        ),
                                        new CompStmt(
                                                new AssignStmt(
                                                        "b",
                                                        new ArithmeticExpr(
                                                                new VariableExpr("a"),
                                                                new ValueExpr(new IntValue(1)),
                                                                1 // '+'
                                                        )
                                                ),
                                                new PrintStmt(new VariableExpr("b"))
                                        )
                                )
                        )
                );

        PrgState program2 = new PrgState(
                new MyStack<>(),
                new MyDictionary<>(),
                new MyList<>(),
                new MyDictionary<>(),
                new MyHeap(),
                ex2
        );
        IRepository repo2 = new Repository(program2,"D:\\Facultate\\Anul 2\\Semestrul 3\\AMP\\Assignments\\A2\\log.txt");
        Controller ctr2 = new Controller(repo2, true);


        // 3)
        // bool a; int v; a=true; (If a Then v=2 Else v=3); Print(v)
        IStmt ex3 =
                new CompStmt(
                        new VariableDeclStmt("a", new BoolType()),
                        new CompStmt(
                                new VariableDeclStmt("v", new IntType()),
                                new CompStmt(
                                        new AssignStmt("a", new ValueExpr(new BooleanValue(true))),
                                        new CompStmt(
                                                new IfStmt(
                                                        new VariableExpr("a"),
                                                        new AssignStmt("v", new ValueExpr(new IntValue(2))),
                                                        new AssignStmt("v", new ValueExpr(new IntValue(3)))
                                                ),
                                                new PrintStmt(new VariableExpr("v"))
                                        )
                                )
                        )
                );

        PrgState program3 = new PrgState(
                new MyStack<>(),
                new MyDictionary<>(),
                new MyList<>(),
                new MyDictionary<>(),
                new MyHeap(),
                ex3
        );
        IRepository repo3 = new Repository(program3,"D:\\Facultate\\Anul 2\\Semestrul 3\\AMP\\Assignments\\A2\\log.txt");
        Controller ctr3 = new Controller(repo3, true);


        // 4)
        VariableDeclStmt varf = new VariableDeclStmt("varf", new StringType()); //string varf
        AssignStmt a1 = new AssignStmt("varf", new ValueExpr(new StringValue("D:\\Facultate\\Anul 2\\Semestrul 3\\AMP\\Assignments\\A2\\test.in"))); //varf = "test.in"
        openReadFileStmt o1 = new openReadFileStmt(new VariableExpr("varf")); //openRFile(varf);

        VariableDeclStmt varc = new VariableDeclStmt("varc", new IntType()); //int varc;
        ReadFileStmt r1 = new ReadFileStmt(new VariableExpr("varf"), "varc"); //readFile(varf,varc);
        PrintStmt p1 = new PrintStmt(new VariableExpr("varc")); //print(varc);
        ReadFileStmt r2 = new ReadFileStmt(new VariableExpr("varf"), "varc"); //readFile(varf,varc);
        PrintStmt p2 = new PrintStmt(new VariableExpr("varc")); //print(varc);

        closeReadFileStmt c1 = new closeReadFileStmt(new VariableExpr("varf"));
        IStmt ex4 = new CompStmt(
                varf,
                new CompStmt(
                        a1,
                        new CompStmt(
                                o1,
                                new CompStmt(
                                        varc,
                                        new CompStmt(
                                                r1,
                                                new CompStmt(
                                                        p1,
                                                        new CompStmt(
                                                                r2,
                                                                new CompStmt(p2, c1)
                                                        )
                                                )
                                        )
                                )
                        )
                )
        );
        PrgState program4 = new PrgState(
                new MyStack<>(),
                new MyDictionary<>(),
                new MyList<>(),
                new MyDictionary<>(),
                new MyHeap(),
                ex4
        );
        IRepository repo4 = new Repository(program4,"D:\\Facultate\\Anul 2\\Semestrul 3\\AMP\\Assignments\\A2\\log.txt");
        Controller ctr4 = new Controller(repo4, true);



        // 5)
        IStmt v_declaration = new VariableDeclStmt("v", new RefType(new IntType())); // Ref int v;
        IStmt a_declaration = new VariableDeclStmt("a", new RefType(new RefType(new IntType()))); // Ref Ref int a;

        IStmt v_new = new NewStmt("v", new ValueExpr(new IntValue(20))); // new(v, 20);
        IStmt a_new = new NewStmt("a", new VariableExpr("v"));     // new(a, v);
        IStmt v_update = new NewStmt("v", new ValueExpr(new IntValue(20)));             // new(v, 30)
        IStmt print_rHa = new PrintStmt(new HeapReadingExpression(new VariableExpr("a")));  // print(rH(rH(a)))

        IStmt ex5 = new CompStmt(
                v_declaration,
                new CompStmt(
                        a_declaration,
                        new CompStmt(
                                v_new,
                                new CompStmt(
                                        a_new,
                                        new CompStmt(
                                                v_update,
                                                print_rHa
                                        )
                                )
                        )
                )
        );

        PrgState program5 = new PrgState(
                new MyStack<>(),
                new MyDictionary<>(),
                new MyList<>(),
                new MyDictionary<>(),
                new MyHeap(),
                ex5
        );
        IRepository repo5 = new Repository(program5,"D:\\Facultate\\Anul 2\\Semestrul 3\\AMP\\Assignments\\A2\\log.txt");
        Controller ctr5 = new Controller(repo5, true);


        // 6)
        IStmt ex6 = new CompStmt(
                new VariableDeclStmt("v", new IntType()),
                new AssignStmt("v", new ValueExpr(new IntValue(2)))
        );
        MyDictionary<String, Type> initialTypeEnv = new MyDictionary<>();
        try{
            System.out.println("Starting type check for program 6...");
            ex6.typechecker(initialTypeEnv);
        }
        catch (MyException e) {
            System.err.println("Type Checker Failed for program 6:");
            System.err.println("Error: " + e.getMessage());
        }
        System.out.println("Program passed type check. Creating PrgState.");
        PrgState program6 = new PrgState(
                new MyStack<>(),
                new MyDictionary<>(),
                new MyList<>(),
                new MyDictionary<>(),
                new MyHeap(),
                ex6
        );
        IRepository repo6 = new Repository(program6, "D:\\Facultate\\Anul 2\\Semestrul 3\\AMP\\Assignments\\A2\\log.txt");
        Controller ctr6 = new Controller(repo6, true);


        // 7)

        IStmt ex7 = new CompStmt(
                new VariableDeclStmt("v", new IntType()),
                new CompStmt(
                        new VariableDeclStmt("a", new RefType(new IntType())),
                        new CompStmt(
                                new AssignStmt("v", new ValueExpr(new IntValue(10))),
                                new CompStmt(
                                        new NewStmt("a", new ValueExpr(new IntValue(22))),
                                        new CompStmt(
                                                new ForkStmt(
                                                        new CompStmt(
                                                                new HeapWritingStmt("a", new ValueExpr(new IntValue(30))),
                                                                new CompStmt(
                                                                        new AssignStmt("v", new ValueExpr(new IntValue(32))),
                                                                        new CompStmt(
                                                                                new PrintStmt(new VariableExpr("v")),
                                                                                new PrintStmt(new HeapReadingExpression(new VariableExpr("a")))
                                                                        )
                                                                )
                                                        )
                                                ),
                                                new CompStmt(
                                                        new PrintStmt(new VariableExpr("v")),
                                                        new PrintStmt(new HeapReadingExpression(new VariableExpr("a")))
                                                )
                                        )
                                )
                        )
                )
        );
        MyDictionary<String, Type> initialTypeEnv2 = new MyDictionary<>();
        try{
            System.out.println("Starting type check for program 7...");
            ex7.typechecker(initialTypeEnv2);
        }
        catch (MyException e){
            System.err.println("Type Checker Failed for program 7:");
            System.err.println("Error: " + e.getMessage());
        }

        PrgState.resetID();
        MyHeap.resetCounter();

        System.out.println("Program passed type check. Creating PrgState.");
        PrgState.resetID();
        PrgState program7 = new PrgState(
                new MyStack<>(),
                new MyDictionary<>(),
                new MyList<>(),
                new MyDictionary<>(),
                new MyHeap(),
                ex7
        );

        IRepository repo7 = new Repository(program7, "D:\\Facultate\\Anul 2\\Semestrul 3\\AMP\\Assignments\\A2\\log.txt");
        Controller ctr7 = new Controller(repo7, true);




        TextMenu menu = new TextMenu();
        menu.add_command(new ExitCommand("0", "exit"));
        menu.add_command(new RunExample("1", ex1.toString(), ctr1));
        menu.add_command(new RunExample("2", ex2.toString(), ctr2));
        menu.add_command(new RunExample("3", ex3.toString(), ctr3));
        menu.add_command(new RunExample("4", ex4.toString(), ctr4));
        menu.add_command(new RunExample("5", ex5.toString(), ctr5));
        menu.add_command(new RunExample("6", ex6.toString(), ctr6));
        menu.add_command(new RunExample("7", ex7.toString(), ctr7));
        menu.show();
    }
}
