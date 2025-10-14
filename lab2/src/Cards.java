import java.util.HashMap;
import java.util.Random;

public class Cards {
    public int randomCards(String playerNum) {
        String[] cards = { "Ace Spades", "2 Spades", "3 Spades", "4 Spades", "5 Spades", "6 Spades", "7 Spades", "8 Spades", "9 Spades", "10 Spades", "Jack Spades", "Queen Spades", "King Spades", "Ace Hearts", "2 Hearts", "3 Hearts", "4 Hearts", "5 Hearts", "6 Hearts", "7 Hearts", "8 Hearts", "9 Hearts", "10 Hearts", "Jack Hearts", "Queen Hearts", "King Hearts", "Ace Clubs", "2 Clubs", "3 Clubs", "4 Clubs", "5 Clubs", "6 Clubs", "7 Clubs", "8 Clubs", "9 Clubs", "10 Clubs", "Jack Clubs", "Queen Clubs", "KingClubs", "Ace Diamonds", "2 Diamonds", "3 Diamonds", "4 Diamonds", "5 Diamonds", "6 Diamonds", "7 Diamonds", "8 Diamonds", "9 Diamonds", "10 Diamonds", "Jack Diamonds", "Queen Diamonds", "King Diamonds" };
        int[] values = { 10, 2, 3, 4, 5, 6, 7, 8, 9, 10, 10, 10, 10, 10, 2, 3, 4, 5, 6, 7, 8, 9, 10, 10, 10, 10, 10, 2, 3, 4, 5, 6, 7, 8, 9, 10, 10, 10, 10, 10, 2, 3, 4, 5, 6, 7, 8, 9, 10, 10, 10, 10};
        int randomNum = 0;
        int handValue = 0;
        System.out.println("player" + playerNum);
        for (int i= 0; i<5; i++){
            randomNum = (int)(Math.random() * 53);
            handValue += values[randomNum];
            System.out.println("card " + (i+1) + ": " + cards[randomNum] + ", value: " + values[randomNum]);
        }
        return handValue;

    }
    public String winner() {
        int handVal1 = randomCards("1");
        int handVal2 = randomCards("2");
        String playerWins = "";
        if (handVal1 > handVal2) {
            playerWins = "player 1";
        }
        else if (handVal1 < handVal2) {
            playerWins = "player 2";
        }
        else if ( handVal1 == handVal2) {
            playerWins = "draw";
        }
        return playerWins;
    }
}
