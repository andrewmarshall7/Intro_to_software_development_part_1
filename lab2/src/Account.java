import java.util.HashMap;

public class Account {
    public int account(double initialMoney, double interestRate){
        double endOfYearBallance = initialMoney;
        int years = 0;
        while (endOfYearBallance <= initialMoney * 2) {
            years += 1;
            endOfYearBallance *= (1+ interestRate/100);
        }
        return years;
    }
}
