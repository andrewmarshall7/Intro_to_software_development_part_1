import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Utils utils = new Utils();
        int userInt = utils.getInt("What is your number");
        String userString = utils.getString("give me a word");
        System.out.println("your number is: " + userInt + " your word is: " + userString);
        System.out.println(theLunchQueue());
        int weightPounds = utils.getInt("Total weight in pounds");
        convertInputToStones(weightPounds);
        int weightKg = utils.getInt("Weight in kg");
        convertInputToPounds(weightKg);
    }
    public static String theLunchQueue() {
        Utils utils = new Utils();
        String mainCourse = utils.getString("What main dish would you like(Fish, Burgers or veg) ?");
        int quantityPotatoes = utils.getInt("How many roast potatoes would you like?");
        int quantitySprouts = utils.getInt("How many Brussel Sprouts would you like?");
        return ("Hello, your lunch is " + mainCourse + " with " + quantityPotatoes + " roast potatoes and " + quantitySprouts + " Brussel sprouts.");
    }
    public static void convertInputToStones(int pounds) {
        int weightStones = pounds / 14;
        int weightPoundsLeftOver = pounds % 14;
        System.out.println(weightStones + " stone " + weightPoundsLeftOver + " pounds ");
    }
    public static void convertInputToPounds(int kg) {
        double kgDouble = (double) kg;
        double weightPounds = kgDouble * 2.20462;
        double weightStones = (weightPounds / 14);
        weightStones = (int) weightStones;
        double weightPoundsLeftOver = weightPounds % 14;
        System.out.println(weightStones + " stone " + weightPoundsLeftOver + " pounds ");
    }
}

