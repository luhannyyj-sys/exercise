public class MealPlan extends PaymentMethod {

    public MealPlan(String name, double bal) {
        super(name, bal);
    }

    @Override
    public void validateAccount() {
        if (balance < 0) {
            System.out.println("Meal plan balance cannot be negative");
        }
    }

    @Override
    public void processPayment(double amount) {
        if (amount <= balance) {
            balance -= amount;
            totalTransactions++;
            System.out.println("Meal Plan Payment Successful");
        } else {
            System.out.println("Not enough meal plan balance");
        }
    }

    @Override
    public String getPaymentStatus() {
        return null;
    }
}

