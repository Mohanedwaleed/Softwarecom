package features.observer;

import java.util.ArrayList;
import java.util.List;

public class Transportation implements Subject {

    private final List<Observer> observers = new ArrayList<>();
    private String data;

    public void setData(String data) {
        this.data = data;
        notifyObservers(); // auto notify on change
    }

    @Override
    public void registerObserver(Observer o) {
        observers.add(o);
    }

    @Override
    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers() {
        for (Observer o : observers) {
            o.update(data);
        }
    }
}
