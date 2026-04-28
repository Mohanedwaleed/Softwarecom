package features.observer;

public class Mills implements Observer {
    @Override
    public void update(String data) {
        System.out.println("Mills received: " + data);
    }
}
