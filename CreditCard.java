public class CreditCard extends PaymentMethod {

    private double creditLimit;

    public CreditCard(String name, double bal, double limit) {
        super(name, bal);
        creditLimit = limit;
    }

    @Override
    public void validateAccount() {
        if (creditLimit < 0) {
            System.out.println("Credit limit cannot be negative");
        }
    }

    @Override
    public void processPayment(double amount) {
        if (amount > balance + creditLimit) {
            System.out.println("Transaction Declined");
        } else {
            balance -= amount;
            totalTransactions++;
            System.out.println("Credit Card Payment Successful");
        }
    }

    @Override
    public String getPaymentStatus() {
        return null;
    }
}
