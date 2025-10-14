import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args){
//        System.out.println("hello");
//
//        Queue<ShoppingBasket> baskets = new LinkedList<>();
//
//        ShoppingBasketItem banana = new ShoppingBasketItem("banana", 5, 5);
//        ShoppingBasketItem apple = new ShoppingBasketItem("apple", 1, 4);
//
//        ShoppingBasket basket1 = new ShoppingBasket();
//        basket1.add(apple);
//        basket1.add(banana);
//        ShoppingBasket basket2 = new ShoppingBasket();
//        basket2.add(apple);
//
//        baskets.add(basket1);
//        baskets.add(basket2);
//
//        processBaskets(baskets);
    HashMap<String, Integer> animalMap = null;
    String[] originalAnimals = {"Zebra", "Lion", "Buffalo"};
    String[] newAnimals = {"Zebra", "Gazelle", "Buffalo", "Zebra"};

    Zoo zoo = new Zoo(originalAnimals, newAnimals);
    zoo.addAnimals(originalAnimals);
    zoo.addAnimals(newAnimals);
    zoo.displayAnimalData();


    }
    public static void processBaskets(Queue<ShoppingBasket> baskets) {
        while (!baskets.isEmpty()) {
            ShoppingBasket contents = baskets.poll();
            System.out.println(contents);
        }

    }

}
