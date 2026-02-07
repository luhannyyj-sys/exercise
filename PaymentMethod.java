public abstract class PaymentMethod implements Payable {

    protected String accountHolder;
    protected double balance;

    public static int totalTransactions = 0;

    public PaymentMethod(String name, double bal) {
        accountHolder = name;
        balance = bal;
    }

    public abstract void validateAccount();
}
