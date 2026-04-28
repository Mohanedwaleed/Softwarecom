package features.observer;

public class FactoryUnit implements Observer {
    @Override
    public void update(String data) {
        System.out.println("Factory received: " + data);
    }
}
