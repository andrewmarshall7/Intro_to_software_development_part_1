public class Bank {
    Account[] storage = new Account[4];
    int accountsInUse = 0;

    public Bank() {
        storage[0] = addAccount("Harris", 101);
        storage[1] = addAccount("Magda", 102);
        storage[2] = addAccount("Callum", 100);
        storage[3] = addAccount("Ali", 100);
    }

    public Account addAccount(String owner, double balance) {
        if (accountsInUse < 4) {
            Account newAccount = new Account(accountsInUse, owner, balance);
            accountsInUse +=1;
            return newAccount;
        }
        else {
            return null;
        }
    }
    public Account getAccount(String owner) {
        for (int j = 0; j < 3; j++) {
            if (storage[j].owner == owner) {
                return storage[j];
            }
        }
        return null;
    }
    public void getDetails() {
        for (Account acc : storage) {
            System.out.println(acc.getDetails());
        }
    }
}
