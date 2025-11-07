
import java.util.LinkedList;

public class Cache<T> {
    private final int n;
    private final LinkedList<T> items;

    public Cache(int n){
        if (n<=0){
            throw new IllegalArgumentException("Can't be negative or zero");
        }
        this.n=n;
        this.items=new LinkedList<>();
    }
    
}
