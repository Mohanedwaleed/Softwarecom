package features.company;

import features.Observers.Observers;

import java.util.ArrayList;

public class Distrbutioncompany extends Company implements Observers {
    double totalWheat;
    ArrayList<String> countries;

    public Distrbutioncompany(String companyName, String companyAddress, String companyProduct, double incomeWeight, double outWeight, double totalWheat, ArrayList<String> countries) {
        super(companyName, companyAddress, companyProduct, incomeWeight, outWeight);
        this.totalWheat = totalWheat;
        this.countries = countries;
    }

    public double getTotalWheat() {
        return totalWheat;
    }

    public void setTotalWheat(double totalWheat) {
        this.totalWheat = totalWheat;
    }

    public ArrayList<String> getCountries() {
        return countries;
    }

    public void setCountries(ArrayList<String> countries) {
        this.countries = countries;
    }

    public void AssingnToPlace(String country, double totalWheat) {
        // function to distbute the wheat
    }

    public void update(String data) {
        System.out.println("Wheat received: " + data);
    }

}
