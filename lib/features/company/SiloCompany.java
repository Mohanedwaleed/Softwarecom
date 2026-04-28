package features.company;

public class SiloCompany extends Company{
    double Storetime ;

    public SiloCompany(String companyName, String companyAddress, CompanyProduct product, double incomeWeight, double outWeight, double storetime) {
        super(companyName, companyAddress, product, incomeWeight, outWeight);
        Storetime = storetime;
    }
}
