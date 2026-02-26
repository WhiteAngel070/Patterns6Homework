package task2;

public class Main {
    public static void main(String[] args) {

        CurrencyExchange exchange = new CurrencyExchange();

        IObserver trader = new Trader("Полина");
        IObserver analytics = new AnalyticsSystem();
        IObserver mobile = new MobileApp();

        exchange.addObserver(trader);
        exchange.addObserver(analytics);
        exchange.addObserver(mobile);

        exchange.setRate("USD", 480);
        exchange.setRate("USD", 520);

        exchange.removeObserver(mobile);

        exchange.setRate("EUR", 600);
    }
}
