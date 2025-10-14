public class Main{
    public static void main(String[] args) {
        Order order1 = new Order(Beverages.beverages.esspresso, Beverages.size.Small);
        System.out.println(order1.toString());
        Order order2 = new Order(Beverages.beverages.latte, Beverages.size.Medium);
        System.out.println(order2.toString());
    }
}