package features.company;

import java.util.ArrayList;

public class Distrbutioncompany extends Company{
    double totalWheat;
    ArrayList<String> countries;

    public Distrbutioncompany(String companyName, String companyAddress, String productName, double productWeight, int productClassification) {
        super(companyName, companyAddress, productName, productWeight, productClassification);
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

    public void AssingnToPlace(String country , double totalWheat){
        // function to distbute the wheat
    }
}
