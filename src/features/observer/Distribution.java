package features.observer;

public class Distribution implements Observer {
    @Override
    public void update(String data) {
        System.out.println("Distribution received: " + data);
    }
}
