public class PaymentMethod {
    String name;
    int cashMoney;

    void processPayment(double amount) {
        cashMoney -= amount;
    }
    String getPaymentDetails(){
        return name + " has: " + cashMoney;
    }
    private void setName(String name){
        this.name = name;
    }
    private void setBalance(int cashMoney){
        this.cashMoney = cashMoney;
    }
    public PaymentMethod(String name, int cashMoney) {
        setName(name);
        setBalance(cashMoney);
    }
}

