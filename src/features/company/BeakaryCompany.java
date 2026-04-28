package features.company;

import java.util.ArrayList;

public class BeakaryCompany extends Company{
    ArrayList<String> Products;

    public BeakaryCompany(String companyName, String companyAddress, String productName, double productWeight, int productClassification) {
        super(companyName, companyAddress, productName, productWeight, productClassification);
    }

    public ArrayList<String> getProducts() {
        return Products;
    }

    public void setProducts(ArrayList<String> products) {
        Products = products;
    }
}
