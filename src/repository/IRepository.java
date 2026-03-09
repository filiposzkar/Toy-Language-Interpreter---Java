package repository;

import model.Exceptions.MyException;
import model.ProgramState.PrgState;

import java.util.List;

public interface IRepository {
    List<PrgState> get_list_of_programs();
    void set_list_of_programs(List<PrgState> new_program_list);
    void add_program(PrgState new_program);
    void save_to_file(PrgState program) throws MyException;
}
