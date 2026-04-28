package features.company;

public class MillsCompany extends Company implements CheckWeight {
    private double WeightAfterGrilling;
    private String CompanyProduct ;

    public MillsCompany(String companyName, String companyAddress, String productName, double productWeight, int productClassification, double incomeWeight, double weightAfterGrilling) {
        super(companyName, companyAddress, productName, productWeight, productClassification);
        this.WeightAfterGrilling = weightAfterGrilling;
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
