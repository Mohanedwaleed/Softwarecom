package features.company;

public class CompanyProduct {
    private String productName;
    private double productWeight;
    private int productClassification;

    public CompanyProduct(String productName, double productWeight, int productClassification) {
        this.productName = productName;
        this.productWeight = productWeight;
        this.productClassification = productClassification;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getProductWeight() {
        return productWeight;
    }

    public void setProductWeight(double productWeight) {
        this.productWeight = productWeight;
    }

    public int getProductClassification() {
        return productClassification;
    }

    public void setProductClassification(int productClassification) {
        this.productClassification = productClassification;
    }
}
