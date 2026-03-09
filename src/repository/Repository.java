package repository;

import model.Exceptions.MyException;
import model.ProgramState.PrgState;
import model.Statements.IStmt;
import model.Values.Value;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;


public class Repository implements IRepository{
    private List<PrgState> list_of_programs;
    private String logFilePath;

    public Repository(PrgState program, String logFilePath) {
        this.list_of_programs = new ArrayList<>();
        this.list_of_programs.add(program);
        this.logFilePath = logFilePath;
    }

    public String get_logFilePath(){
        return this.logFilePath;
    }

    @Override
    public List<PrgState> get_list_of_programs(){
        return list_of_programs;
    }

    @Override
    public void set_list_of_programs(List<PrgState> new_program_list) {
        this.list_of_programs = new_program_list;
    }

    @Override
    public void add_program(PrgState new_program) {
        this.list_of_programs.add(new_program);
    }

    // logPrgStateExec
//    @Override
//    public void save_to_file(PrgState program) throws MyException {
//        try{
//            PrintWriter log_file = new PrintWriter(new BufferedWriter(new FileWriter(logFilePath, true)));
//            // PrintWriter is used to write to a file
//            // FileWriter holds the path of the file; it creates a FileDescriptor, and the reader keeps a reference to that descriptor
//            // we have "true" as the second argument because we want to add new text to the log file, not overwrite it (which would have been with "false")
//            // the BufferedReader reads large chunks of bytes from the file "held" in the FileWriter
//            // so -> FileWriter: knows where the file is stored
//            //       BufferedReader: knows how to read bytes from the file held in FileWriter
//            //       PrintWriter: used to write to a file
//
//            if (this.list_of_programs.isEmpty()){
//                return;
//            }
//
//            PrgState prg = this.list_of_programs.getFirst();  //not sure if this is correct!!
//
//            log_file.println("Program ID: " + program.getID());
//
//            log_file.println("ExeStack for Thread " + program.getID() + ": ");
//            for (IStmt current_statement : prg.getExeStack().get_content()){
//                log_file.println(current_statement.toString());
//            }
//
//            log_file.println("SymTable for Thread " + program.getID() + ": ");
//            for(var current_entry : prg.getSymbolsTable().get_content()){
//                log_file.println(current_entry.getKey() + "-->" + current_entry.getValue());
//            }
//
//            log_file.println("Output List for Thread " + program.getID() + ": ");
//            for (Value current_value : prg.getOutputsList().get_content()){
//                log_file.println(current_value.toString());
//            }
//
//            log_file.println("File Table for Thread " + program.getID() + ": ");
//            for (var current_entry : prg.getFileTable().get_content()){
//                log_file.println(current_entry.getKey() + "-->" + current_entry.getValue());
//            }
//
//            log_file.println("Heap for Thread " + program.getID() + ": ");
//            for (var current_entry : prg.getHeap().get_content()){
//                log_file.println(current_entry.getKey() + "->" + current_entry.getValue());
//            }
//        }
//        catch(IOException e){
//            throw new MyException("Error: " + e.getMessage());
//        }
//
//    }


    @Override
    public void save_to_file(PrgState program) throws MyException {
        // try-with-resources ensures the file is CLOSED and FLUSHED automatically
        try (PrintWriter log_file = new PrintWriter(new BufferedWriter(new FileWriter(logFilePath, true)))) {

            log_file.println("--------------------------------------------------");
            log_file.println("Program ID: " + program.getID());

            // Use 'program' (the parameter), not 'prg' from the list
            log_file.println("ExeStack:");
            for (IStmt current_statement : program.getExeStack().get_content()) {
                log_file.println("    " + current_statement.toString());
            }

            log_file.println("SymTable:");
            for (var current_entry : program.getSymbolsTable().get_content()) {
                log_file.println("    " + current_entry.getKey() + " --> " + current_entry.getValue());
            }

            log_file.println("Output List:");
            for (Value current_value : program.getOutputsList().get_content()) {
                log_file.println("    " + current_value.toString());
            }

            log_file.println("File Table:");
            for (var current_entry : program.getFileTable().get_content()) {
                log_file.println("    " + current_entry.getKey() + " --> " + current_entry.getValue());
            }

            log_file.println("Heap:");
            for (var current_entry : program.getHeap().get_content()) {
                log_file.println("    " + current_entry.getKey() + " -> " + current_entry.getValue());
            }
            log_file.println("--------------------------------------------------\n");

        } catch (IOException e) {
            throw new MyException("File Error: " + e.getMessage());
        }
    }

}
