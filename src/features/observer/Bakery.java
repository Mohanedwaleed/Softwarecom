package features.observer;

public class Bakery implements Observer {
    @Override
    public void update(String data) {
        System.out.println("Bakery received: " + data);
    }
}
