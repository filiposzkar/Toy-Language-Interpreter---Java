package controller;

import model.ADTs.IHeap;
import model.ADTs.MyStack;
import model.Exceptions.*;
import model.ProgramState.PrgState;
import model.Statements.IStmt;
import model.Values.RefValue;
import model.Values.Value;
import repository.IRepository;

import java.io.IOException;
import java.util.*;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

public class Controller {
    private IRepository repo;
    private boolean display_flag;
    private ExecutorService executor;

    public Controller(IRepository repo, boolean display_flag){
        this.repo = repo;
        this.display_flag = display_flag;
    }
    public IRepository get_repo(){
        return this.repo;
    }
    public boolean get_display_flag(){
        return this.display_flag;
    }


    public void one_step_for_all_programs(List<PrgState> prgList) {
        try{
            // before the execution, print the PrgState List into the log file
            prgList.forEach(prg -> {
                try{
                    repo.save_to_file(prg);
                }
                catch (MyException e) {
                    //throw new SavetoFileError();
                    System.err.println("Error during pre-step logging for thread " + prg.getID() + ": " + e.getMessage());
                }
            });

            // run simultaneously one step for each of the existing program states

            // Callable is an interface from Java's concurrency framework: it represents a task that executes and returns a result
            // Callable allows the executed task (oneStep in our case) to return the newly created PrgState to the Controller and also catches the exceptions

            // PrgList.stream() = takes the input List<PrgState> (the list of active threads) and creates a sequential stream of PrgState objects
            // .map((PrgState p) -> ... ) = transforms each individual PrgState p in the stream into a new object: a Callable; the result is a stream of Callable<PrgState> objects
            // (Callable<PrgState>)(() -> {return p.one_step();}) = the lambda expression, it creates a callable task that, when run, will execute p.one_step() and return the resulting PrgState (null or a new child thread)
            // .collect(Collectors.toList()) = gathers all the resulting Callable tasks into a new List
            List<Callable<PrgState>> call_list = prgList.stream().map((PrgState p) -> (Callable<PrgState>)(() -> {return p.one_step();})).collect(Collectors.toList());



            // executor = a service that manages and runs threads
            // invokeAll(call_list) = this method takes the call_list and submits all of them to the executor for execution; it then waits for all tasks to complete
            // Result: It returns a List<Future<PrgState>>
            // A Future is a handle (or promise) to a result that will eventually be available after the task completes.

            // .stream().map(future -> ...) = this starts processing the list of Future objects returned by the executor
            // stream() = converts List<Future<PrgState>> into a stream for efficient processing
            // .map(future -> ...): This is the transformation step. It takes each Future<PrgState> and tries to extract the actual PrgState result from it

            // future.get(): this method retrieves the result of the Callable task; this is the point where the PrgState.one_step() result is obtained.
            // if the thread executed a ForkStmt, future.get() returns the newly created child PrgState
            // else, future.get() returns null

            // .filter(p -> p != null) = the stream currently contains a mix of PrgState objects(the new child threads) and null values
            // this filtering removes all the null values; threads that executed non ForkStmt return null and are discarded here
            // Result => only the newly created child threads continue in the stream

            // .collect(Collectors.toList()) = gathers the remaining elements into a List<PrgState>
            // Final Result => the list contains all the new threads that were created during the execution cycle

            List<PrgState> newPrgList = executor.invokeAll(call_list).stream().map(future -> {
                try{
                    return future.get();
                }
                catch(InterruptedException e) { // the Controller's thread that is calling future.get() was interrupted while waiting for the result
                    System.err.println("Thread interrupted while waiting for result: " + e.getMessage());
                    return null;
                }
                catch(java.util.concurrent.ExecutionException e) { // the worker thread (the one running p.one_step()) threw an error
                    System.err.println("Thread failed during execution: " + e.getCause().getMessage());
                    return null;
                }
            }).filter(p -> p != null).collect(Collectors.toList());

            // add the new created threads to the list of existing threads
            prgList.addAll(newPrgList);

            // after the execution, print the PrgState list into the log file
            prgList.forEach(prg -> {
                try{
                    repo.save_to_file(prg);
                }
                catch (MyException e) {
                    //throw new SavetoFileError();
                    System.err.println("Error during pre-step logging for thread " + prg.getID() + ": " + e.getMessage());
                }
            });

            // save the current programs in the repository
            repo.set_list_of_programs(prgList);

        }
        catch(InterruptedException e) {
            System.err.println("Thread execution failed: " + e.getMessage());
        }
    }


    public void all_steps_for_all_programs() throws MyException { //executes an entire program with all its statements
        // this line sets that at most two of your active programs(threads) will execute simultaneously on the CPU at any given moment
        executor = Executors.newFixedThreadPool(2);

        // remove the completed programs
        // remove_completed_program = filters out any program states whose execution stack is empty (threads that finished during previous execution cycles)
        List<PrgState> prgList = remove_completed_program(repo.get_list_of_programs());
        PrgState referencePrg = prgList.get(0);

        // the while condition is the termination condition for the entire interpreter; execution continues as long as there is at least one active thread remaining
        while(prgList.size() > 0){
            remove_unreachable_addresses(); // garbage collector
            for (PrgState prg : prgList) {
                System.out.println("\n--- STATE BEFORE STEP (Thread ID: " + prg.getID() + ") ---");
                displayProgramState(prg);
                repo.save_to_file(prg);
            }
            one_step_for_all_programs(prgList); // execution time

            prgList = remove_completed_program(repo.get_list_of_programs()); // remove the completed programs
            for (PrgState prg : prgList) {
                System.out.println("\n--- STATE AFTER STEP (Thread ID: " + prg.getID() + ") ---");
                displayProgramState(prg);
                repo.save_to_file(prg);
            }
        }
        // this shuts down the executor service immediately and any threads that haven't started executing are discarded
        executor.shutdownNow();

        // here the repository still contains at least one Completed Prg and its List<PrgState> is not empty
        // Note that oneStepForAllPrg calls the method
        // setPrgList of repository in order to change the repository

        // update the repository state (with the list of programs that should be empty, if the while loop executed correctly)

//        if (!repo.get_list_of_programs().isEmpty()) {
//            System.out.println("FINAL OUTPUT: " + repo.get_list_of_programs().get(0).getOutputsList());
//        }

        System.out.println("FINAL OUTPUT: " + referencePrg.getOutputsList().toString());
        repo.set_list_of_programs(prgList);
    }


    private void displayProgramState(PrgState program) {
        System.out.println("Execution Stack:\n" + program.getExeStack());
        System.out.println("Symbol Table:\n" + program.getSymbolsTable());
        System.out.println("Output:\n" + program.getOutputsList());
        System.out.println("Heap:\n" + program.getHeap());
    }

    private List<Integer> get_address_from_SymTable(Collection<Value> SymTable_values) {
        return SymTable_values.stream().filter(v -> v instanceof RefValue).map(v -> ((RefValue) v).get_address()).collect(Collectors.toList());
        // .filter(v -> v instanceof RefValue) = takes all the RefValue entries from SymTable
        // .map(v -> ((RefValue) v).get_address()) = extracts the addresses inside them
        // .collect(Collectors.toList()) = returns these addresses in a List<Integer>
    }

    private Set<Integer> get_reachable_addresses(List<PrgState> prgList) {
        // getting the set of all root addresses from all SymTables
        Set<Integer> roots = new HashSet<>();

        // iterating over every active thread
        for (PrgState prg : prgList){
            // collecting addresses from the SymTable of the current thread
            roots.addAll(get_address_from_SymTable(prg.getSymbolsTable().all_values()));
        }
        Set<Integer> reachable = new HashSet<>(roots);

        // all threads share the same Heap; we use the Heap from the first thread
        if(prgList.isEmpty()) {
            return reachable;
        }
        IHeap heap = prgList.getFirst().getHeap();

        boolean changed = true;
        while(changed) {
            changed = false;
            Set<Integer> newly_reachable = new HashSet<>();

            for (Map.Entry<Integer, Value> entry : heap.get_content()) {
                Integer current_address = entry.getKey();
                Value current_value = entry.getValue();

                // checking if the value stored at this reachable address is a RefValue
                if(current_value instanceof RefValue) {
                    Integer address = ((RefValue) current_value).get_address();

                    // if the address stored in RefValue is not yet reachable
                    if(!reachable.contains(address)){
                        newly_reachable.add(address);
                        changed = true; // found a new reachable address
                    }
                }
            }
            reachable.addAll(newly_reachable);
        }
        return reachable;

    }

    private void remove_unreachable_addresses() throws MyException {
        List<PrgState> prgList = repo.get_list_of_programs();
        if(prgList.isEmpty()){
            return;
        }
        Set<Integer> reachable = get_reachable_addresses(prgList);
        IHeap heap = prgList.getFirst().getHeap();

        Set<Integer> address_to_remove = new HashSet<>();
        for (Map.Entry<Integer, Value> entry : heap.get_content()){
            if(!reachable.contains(entry.getKey())) {
                address_to_remove.add(entry.getKey());
            }
        }
        for (Integer address : address_to_remove) {
            heap.remove(address);
        }
    }

    public List<PrgState> remove_completed_program(List<PrgState> inPrgList) {
        return inPrgList.stream().filter(p->p.isNotCompleted()).collect(Collectors.toList());
        // removes all program states for which isNotCompleted returns false and then returns
        // for (PrgState p : inPrgList ) {
        //   if(p.isNotCompleted()) {
        //      newList.add(p);
        //   }
        // }
    }
}
