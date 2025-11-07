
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
    public void add(T item){
        items.add(item);
        if ( items.size()> n){
            items.removeFirst();
        }
    }
    public boolean remove (T item){
        return items.remove(item);
    }
    public boolean exists (T item){
        return items.contains(item);
    }
    public T getFirst(){
        if(items.isEmpty()){
            return null;
        }
        return items.getFirst();
    }
    public T getLast(){
        if (items.isEmpty()){
            return null;
        }
        return items.getLast();
    }
    public T getItemByIndex(int i){
        if (i<0 || i >= items.size()){
            return null;
        }
        return items.get(i);
    }
    public String getState() {
        return items.toString();
    }
}
