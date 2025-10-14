public class Order extends Beverages{
    static int ordersTaken = 0;
    String orderName;
    public Order(beverages beverage, size mySize){
        this.orderName = "Order " + ordersTaken++;
        super.beverage = beverage;
        super.mySize = mySize;

    }
    public String toString(){
        return "order: " + orderName + " drink: " + beverage + " size: " + mySize;
    }


}
