public class Main {
    public static void main(String[] args) {
        //part 1
        Account firstAccount = new Account(1, "Andrew", 100);
        //System.out.println(firstAccount.getDetails());
        firstAccount.Deposit(10);
        firstAccount.Withdraw(5);
        //System.out.println(firstAccount.getDetails());
        //part 2
        Account seccondAccount = new Account(2, "Sharj", 101);
        Account thirdAccount = new Account(3, "Tyler", 102);
        Account[] Accounts = {firstAccount, seccondAccount, thirdAccount};
        for (Account account : Accounts) {
            System.out.println(account.getDetails());
        }
        //part 3
        Account accountWithInterest = new Account(4, "George", 100);
        System.out.println(accountWithInterest.getDetails());
        accountWithInterest.AddInterest();
        System.out.println(accountWithInterest.getDetails());
        Account partnerAccount = accountWithInterest;
        partnerAccount.AddInterest();
        System.out.println(partnerAccount.getDetails());
        System.out.println(accountWithInterest.getDetails());// both accounts change
        Program program = new Program();
        program.processAccount(firstAccount);
        System.out.println(firstAccount.getDetails());
        int k = 100;
        incInt(k);
        System.out.println(k);
        Bank bank = new Bank();
        bank.getDetails();
        System.out.println(bank.getAccount("Magda").getDetails());

        CarRental[] fleet = new CarRental[5];
        fleet[0] = new CarRental(1, "ford", true);
        fleet[1] = new CarRental(2, "Mini", true);
        fleet[2] = new CarRental(3, "bmw", true);
        fleet[3] = new CarRental(4, "audi", true);
        fleet[4] = new CarRental(5, "hyundai", true);
        System.out.println(fleet[0].getDetails());
        System.out.println(fleet[1].bookCar());
        System.out.println(fleet[1].bookCar());


    }

    private static void incInt(int x) {
        x++;
    }
}

