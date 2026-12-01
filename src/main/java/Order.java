import java.util.ArrayList;

public class Order {

    private ArrayList<MenuItem> items;

    public Order(ArrayList<MenuItem> items) {
        this.items = new ArrayList<MenuItem>();
    }

    public void add(MenuItem item){
        items.add(item);
    }
}
