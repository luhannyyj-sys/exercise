import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Payable> paymentQueue = new ArrayList<>();

        CreditCard card = new CreditCard("Emma", 200, 300);
        MealPlan meal = new MealPlan("Emma", 100);

        paymentQueue.add(card);
        paymentQueue.add(meal);

        for (int i = 0; i < paymentQueue.size(); i++) {
            Payable p = paymentQueue.get(i);
            p.processPayment(50);
        }

        System.out.println("Total Transactions: " 
                + PaymentMethod.totalTransactions);
    }
}
