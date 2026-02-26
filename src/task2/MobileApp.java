package task2;

public class MobileApp implements IObserver {

    @Override
    public void update(String currency, double rate) {
        System.out.println("Мобильное приложение отправило уведомление: "
                + currency + " = " + rate);
    }
}
