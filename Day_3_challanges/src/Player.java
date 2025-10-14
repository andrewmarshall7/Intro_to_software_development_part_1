import java.util.HashMap;

public class Player {
    String name;
    Card[] playerCards = new Card[5];
    CardManager cardManager = new CardManager();
    public Player(String name) {
        this.name = name;
        for (int p = 0; p < 5; p++) {
            Card newCard = cardManager.deal();
            this.playerCards[p] = newCard;
        }
    }
    public String showHand() {
        String hand = "card 1 " + playerCards[0].cardDetails() + "\n card 2 " + playerCards[1].cardDetails() + "\n card 3 " + playerCards[2].cardDetails() + "\n card 4 " + playerCards[3].cardDetails() + "\n card 5 " + playerCards[4].cardDetails();
        return hand;
    }
    public int totalVal() {
        int val = 0;
        for (int t = 0; t<5; t++) {
            val += playerCards[t].value;
        }
        return val;
    }
}
