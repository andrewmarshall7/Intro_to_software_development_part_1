public class Account {
    int id;
    String owner;
    double balance;

    public Account (int id, String owner, double balance) {
        this.id = id;
        this.owner = owner;
        this.balance = balance;
    }

    void Deposit(double amount){
        if (amount < 0) {
            System.out.println("invalid amount. ");
        }
        else {
            balance += amount;
        }

    }
    void Withdraw(double amount){
        if (amount > balance) {
            System.out.println("Not enough in balance. ");
        }
        else {
            balance -= amount;
        }
    }
    public String getDetails() {
        String userDetails = "ID: " + id + ", Owner: " + owner + ", Balance: £" + balance;
        return userDetails;
    }
    //part 3
    public void AddInterest() {
        balance *= 1.025;
    }
}
