package task2;

public class AnalyticsSystem implements IObserver {

    @Override
    public void update(String currency, double rate) {
        if (rate > 500) {
            System.out.println("Аналитика: " + currency + " сильно вырос!");
        } else {
            System.out.println("Аналитика: курс " + currency + " стабилен.");
        }
    }
}
