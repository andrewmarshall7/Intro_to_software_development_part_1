public class Card {
    String name;
    int value;
    boolean dealt;

    public Card(String name, int value, boolean dealt) {
        this.name = name;
        this.value = value;
        this.dealt = dealt;
    }

    public String cardDetails() {
        String thisCardDetails = "card name: " + name + " value: " + value + " dealt: " + dealt;
        return thisCardDetails;
    }
}
