import java.util.ArrayList;
import java.util.Collections;

public class Main{
    public static void main(String[] args) {
        Account acc = new Account(001, 100.0, "Andrew");
        Account acc1 = new Account(002, 105, "George");
        Account acc2 = new Account(003, 101, "Sharj");
        Account acc3 = new Account(004, 104, "Byler");
        ArrayList<Account> account = new ArrayList<>();
        account.add(acc);
        account.add(acc1);
        account.add(acc2);
        account.add(acc3);
        Collections.sort(account);
        for (Account a : account) {
            System.out.println(a.getDetails());
        }

    }
}
