package model.ADTs;
import java.util.List;

public interface IList<T> {
    void add(T value);
    T get(int index);
    List<T> get_content();
    int get_size();
    String toString();
}
