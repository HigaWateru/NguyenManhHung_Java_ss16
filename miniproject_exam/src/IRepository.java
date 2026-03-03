import java.util.ArrayList;

public interface IRepository<T> {
    boolean add(T item);
    boolean removeById(String id);
    T findById(String id);
    ArrayList<Product> findAll();
}
