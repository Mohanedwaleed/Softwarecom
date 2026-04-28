package features.observer;

public class Store implements Observer {
    @Override
    public void update(String data) {
        System.out.println("Store received: " + data);
    }
}
