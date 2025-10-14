import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

public class CoffeeShopManager {
    HashMap<Beverages.beverages, Double> menu = new HashMap<>();
    ArrayList<Order> completedOrders = new ArrayList<>();
    Queue<Order> ordersWaiting = new LinkedList<>();
    public void addOrders(Order order) {
        ordersWaiting.add(order);
    }
    public void proccessOrder(Order order){
        ordersWaiting.remove(order);
        completedOrders.add(order);
    }
    // show orders in completed and sum total revenue.
}
