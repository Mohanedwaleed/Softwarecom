package features.company;

public class MillsCompany extends Company {
    private double WeightAfterGrilling;
    private CompanyProduct product;

    public MillsCompany(String companyName, String companyAddress, CompanyProduct product, double incomeWeight, double outWeight, double weightAfterGrilling, CompanyProduct product1) {
        super(companyName, companyAddress, product, incomeWeight, outWeight);
        WeightAfterGrilling = weightAfterGrilling;
        this.product = product1;
    }

    public void setWeightAfterGrilling(double weightAfterGrilling) {
        WeightAfterGrilling = weightAfterGrilling;
    }

    @Override
    public CompanyProduct getProduct() {
        return product;
    }

    @Override
    public void setProduct(CompanyProduct product) {
        this.product = product;
    }

    public void checkWeight (double incomeWeight,double outWeight){
        if (outWeight == incomeWeight){
            System.out.println("weight is correct ");
        }else
            System.out.println("weight is not correct ");
    }


}
