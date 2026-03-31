package compo1;

public class RBI {
    private Customer cust;
    private Account acc;

    public RBI() {

    }

    public void readDetails() {
        cust = new Customer();
        cust.readCustomerDetails();
        acc = new Account();
        acc.readAccDetails();
    }

    public void showDetails() {
        cust.showCustomerDetails();
        acc.showAccDetails();
    }
}
