package features.company;

public class CompanyProduct {
    String productName;
    String manifuctionDate;
    String productExperiDate;
    double productWeight;
    int productClassification;

    public CompanyProduct(String productName, String manifuctionDate, String productExperiDate, double productWeight, int productClassification) {
        this.productName = productName;
        this.manifuctionDate = manifuctionDate;
        this.productExperiDate = productExperiDate;
        this.productWeight = productWeight;
        this.productClassification = productClassification;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getManifuctionDate() {
        return manifuctionDate;
    }

    public void setManifuctionDate(String manifuctionDate) {
        this.manifuctionDate = manifuctionDate;
    }

    public String getProductExperiDate() {
        return productExperiDate;
    }

    public void setProductExperiDate(String productExperiDate) {
        this.productExperiDate = productExperiDate;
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
