public class Main {
    public static void main() {
        CardManager cardManager = new CardManager();
        Card c = cardManager.deal();
        System.out.println(c.cardDetails());
        Player player1 = new Player("andrew");
        System.out.println(player1.name +": "+ player1.showHand());
        System.out.println(player1.name + ": " + player1.totalVal());
        Player player2 = new Player("tyler");
        System.out.println(player2.name + ": " + player2.showHand());
        System.out.println(player2.name + ": " + player2.totalVal());

        if (player1.totalVal() > player2.totalVal()) {
            System.out.println(player1.name + " wins!");
        }
        else if (player2.totalVal() > player1.totalVal()) {
            System.out.println(player2.name + " wins! ");
        }
        else {
            System.out.println("Draw!!");
        }
    }
}