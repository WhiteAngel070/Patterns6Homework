package task2;

public class Trader implements IObserver {
    private String name;

    public Trader(String name) {
        this.name = name;
    }

    @Override
    public void update(String currency, double rate) {
        System.out.println("Трейдер " + name +
                " получил обновление: " +
                currency + " = " + rate);
    }
}
