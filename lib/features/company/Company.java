package features.company;

public class Company {
    private String companyName;
    private String companyAddress;
    private CompanyProduct product;
    private double incomeWeight;
    private double outWeight;

    public Company(String companyName, String companyAddress, CompanyProduct product, double incomeWeight, double outWeight) {
        this.companyName = companyName;
        this.companyAddress = companyAddress;
        this.product = product;
        this.incomeWeight = incomeWeight;
        this.outWeight = outWeight;
    }

    public String getCompanyName() {
        return companyName;
    }
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getCompanyAddress() {
        return companyAddress;
    }
    public void setCompanyAddress(String companyAddress) {
        this.companyAddress = companyAddress;
    }

    public CompanyProduct getProduct() {
        return product;
    }
    public void setProduct(CompanyProduct product) {
        this.product = product;
    }



    public double getIncomeWeight() {
        return incomeWeight;
    }

    public void setIncomeWeight(double incomeWeight) {
        this.incomeWeight = incomeWeight;
    }


    public void setOutWeight(double outWeight) {
        this.outWeight = outWeight;
    }


}
