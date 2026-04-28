package features.company;

public class MillsCompany extends Company implements CheckWeight {

    public MillsCompany(String companyName, String companyAddress, String productName, double productWeight, int productClassification, double incomeWeight, double weightAfterGrilling) {
        super(companyName, companyAddress, productName, productWeight, productClassification);
    }

    @Override
    public void checkWeight (double incomeWeight,double outWeight){
        if (outWeight == incomeWeight){
            System.out.println("weight is correct ");
        }else
            System.out.println("weight is not correct ");
    }


}
