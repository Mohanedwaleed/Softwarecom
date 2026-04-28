package features.company;

import java.util.ArrayList;

public class BeakaryCompany extends Company{
    ArrayList<String> Products;

    public BeakaryCompany(String companyName, String companyAddress, CompanyProduct product, double incomeWeight, double outWeight, ArrayList<String> products) {
        super(companyName, companyAddress, product, incomeWeight, outWeight);
        Products = products;
    }

    public ArrayList<String> getProducts() {
        return Products;
    }

    public void setProducts(ArrayList<String> products) {
        Products = products;
    }
}
