package model.ADTs;
import java.util.List;
import java.util.ArrayList;

public class MyList<T> implements IList<T> {
    private List<T> list = new ArrayList<>();

    @Override
    public void add(T value){
        list.add(value);
    }
    @Override
    public T get(int index){
        return list.get(index);
    }
    @Override
    public List<T> get_content(){
        return new ArrayList<>(list); //this creates a copy of our list (for safety)
    }
    @Override
    public int get_size(){
        return list.size();
    }
    @Override
    public String toString(){
        return list.toString();
    }
}
