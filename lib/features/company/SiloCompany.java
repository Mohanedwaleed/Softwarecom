package features.company;

public class SiloCompany extends Company{
    double Storetime ;

    public SiloCompany(String companyName, String companyAddress, String productName, double productWeight, int productClassification, double storetime) {
        super(companyName, companyAddress, productName, productWeight, productClassification);
        Storetime = storetime;
    }

    
}
