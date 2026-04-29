
public class CheckWeight {

    // single instance
    private static CheckWeight instance;

    // private constructor
    private CheckWeight() {}

    // get instance method
    public static CheckWeight getInstance() {
        if (instance == null) {
            instance = new CheckWeight();
        }
        return instance;
    }

    // method from your system
    public void checkWeight(double incomeWeight, double outWeight) {
        if (incomeWeight == outWeight) {
            System.out.println("Weight is correct");
        } else {
            System.out.println("Weight is NOT correct");
        }
    }
}