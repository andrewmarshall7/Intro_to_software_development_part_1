public class Account implements Comparable<Account> {
    int id;
    double ballance;
    String owner;
    Account(int id, double ballance, String owner) {
        this.id = id;
        this.ballance = ballance;
        this.owner = owner;
    }
    void withdraw(double amount) {
        // exception IllegalArgumentException if resulting ballance negative
        if ((ballance-amount) <0) {
            throw new IllegalArgumentException("Insufficient funds");
        }
        else {
            ballance -= amount;
        }
        close();
    }
    void deposit(double amount) {
        ballance += amount;
    }
    void close() {
        System.out.println("Account " + id + " is closed.");
    }
    String getDetails() {
        String detailsString = "ID: " + id + " Ballance: £" + ballance + " Owner: " + owner;
        return detailsString;
    }
    @Override
//    public int compareTo(Account other) {
//        return (int)(this.ballance - other.ballance);
//    }
    public int compareTo(Account other) {
        return (int)(this.owner.compareTo(other.owner));
    }
}
