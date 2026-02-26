package task1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        PaymentContext context = new PaymentContext();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Выберите способ оплаты: 1 - Карта, 2 - PayPal, 3 - Криптовалюта");
        int choice = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Введите сумму оплаты:");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        switch (choice) {
            case 1:
                System.out.println("Введите номер карты:");
                String card = scanner.nextLine();
                context.setPaymentStrategy(new CreditCardPayment(card));
                break;
            case 2:
                System.out.println("Введите email PayPal:");
                String email = scanner.nextLine();
                context.setPaymentStrategy(new PayPalPayment(email));
                break;
            case 3:
                System.out.println("Введите адрес криптовалютного кошелька:");
                String wallet = scanner.nextLine();
                context.setPaymentStrategy(new CryptoPayment(wallet));
                break;
            default:
                System.out.println("Неверный выбор!");
                return;
        }

        context.pay(amount);
        scanner.close();
    }
}
