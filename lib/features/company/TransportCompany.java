package features.company;

public class TransportCompany extends Company{
    String method;
    double WeightTransport;
    String LocationFrom, LocatonTo;
    String EstimatedTimeTransport;

    public TransportCompany(String companyName, String companyAddress, CompanyProduct product, double incomeWeight, double outWeight, String method, double weightTransport, String locationFrom, String locatonTo, String estimatedTimeTransport) {
        super(companyName, companyAddress, product, incomeWeight, outWeight);
        this.method = method;
        WeightTransport = weightTransport;
        LocationFrom = locationFrom;
        LocatonTo = locatonTo;
        EstimatedTimeTransport = estimatedTimeTransport;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public double getWeightTransport() {
        return WeightTransport;
    }

    public void setWeightTransport(double weightTransport) {
        WeightTransport = weightTransport;
    }

    public String getLocationFrom() {
        return LocationFrom;
    }

    public void setLocationFrom(String locationFrom) {
        LocationFrom = locationFrom;
    }

    public String getLocatonTo() {
        return LocatonTo;
    }

    public void setLocatonTo(String locatonTo) {
        LocatonTo = locatonTo;
    }

    public String getEstimatedTimeTransport() {
        return EstimatedTimeTransport;
    }

    public void setEstimatedTimeTransport(String estimatedTimeTransport) {
        EstimatedTimeTransport = estimatedTimeTransport;
    }
}
