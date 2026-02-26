package task1;

public class CreditCardPayment implements IPaymentStrategy {

    private String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Оплата " + amount + " с помощью банковской карты " + cardNumber);
    }
}
