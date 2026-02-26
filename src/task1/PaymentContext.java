package task1;

public class PaymentContext {

    private IPaymentStrategy strategy;

    public void setPaymentStrategy(IPaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void pay(double amount) {
        if (strategy == null) {
            System.out.println("Способ оплаты не выбран!");
        } else {
            strategy.pay(amount);
        }
    }
}
