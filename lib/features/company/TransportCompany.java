package features.company;

public class TransportCompany extends Company{
    String method;
    double WightTransport;
    String LocationFrom, LocatonTo;
    String StmatedTimeTransport;

    public TransportCompany(String companyName, String companyAddress, CompanyProduct product, double incomeWeight, double outWeight, String method, double wightTransport, String locationFrom, String locatonTo, String stmatedTimeTransport) {
        super(companyName, companyAddress, product, incomeWeight, outWeight);
        this.method = method;
        WightTransport = wightTransport;
        LocationFrom = locationFrom;
        LocatonTo = locatonTo;
        StmatedTimeTransport = stmatedTimeTransport;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public double getWightTransport() {
        return WightTransport;
    }

    public void setWightTransport(double wightTransport) {
        WightTransport = wightTransport;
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

    public String getStmatedTimeTransport() {
        return StmatedTimeTransport;
    }

    public void setStmatedTimeTransport(String stmatedTimeTransport) {
        StmatedTimeTransport = stmatedTimeTransport;
    }
}
