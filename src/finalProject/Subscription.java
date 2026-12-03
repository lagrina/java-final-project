package finalProject;

public class Subscription {
    private String subscriptionName;
    private NetworkBandwidth networkBandwidth;
    private User user;

    public Subscription(String subscriptionName, NetworkBandwidth networkBandwidth) {
        this.subscriptionName = subscriptionName;
        this.networkBandwidth = networkBandwidth;
    }

    public String getSubscriptionName() {
        return subscriptionName;
    }

    public void setSubscriptionName(String subscriptionName) {
        this.subscriptionName = subscriptionName;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public NetworkBandwidth getNetworkBandwidth() {
        return networkBandwidth;
    }

    public void setNetworkBandwidth(NetworkBandwidth networkBandwidth) {
        this.networkBandwidth = networkBandwidth;
    }
    // //get all bills regardless of the year
    // public LinkedList<Bill> getBills() {
    // return bills;
    // }
    //
    // public void setBills(LinkedList<Bill> bills) {
    // this.bills = bills;
    // }
    // //add bills to the linkedlist
    // public void addBill(Bill bill){
    // bills.add(bill);
    // }
    // //filter bills by year
    // public LinkedList<Bill> getBillByYear(int targetYear) {
    // LinkedList<Bill> filteredBillsByYear = new LinkedList<>();
    //
    // for (Bill bill: bills){
    // if(bill.getYear() == targetYear){
    // filteredBillsByYear.add(bill);
    // }
    // }
    //
    // return filteredBillsByYear;
    // }

    public void displayInfo(String subscriptionType) {
        System.out.println("\n================================================================================");

        if (subscriptionType.equalsIgnoreCase("premium")) {
            System.out.println("PREMIUM USER SUBSCRIPTION");
            System.out.println("- A prepayment subscription plan valid for 12 months");
            System.out.println("--------------------------------------------------------------------------------");
            System.out.println("> Premium User Benefits:");
            System.out.println("  - 10% discount on the calculated total annual bill");
            System.out.println("  - No monthly payment");
            System.out.println("  - One-time payment valid for the next 12 months of the subscription period");
            System.out.println("\n> Premium User Terms of Service:");
            System.out.println("  - No refunds for prepayment");
            System.out.println("  - Cancellation of premium subscription is permissible");
            System.out.println("  - After the cancellation of the premium subscription, service termination");
            System.out.println("    occurs after the 12 months end and will not be renewed in the next billing period");

        } else if (subscriptionType.equalsIgnoreCase("regular")) {
            System.out.println("REGULAR USER SUBSCRIPTION");
            System.out.println("- A postpaid monthly plan");
            System.out.println("--------------------------------------------------------------------------------");
            System.out.println("> Regular User Benefits:");
            System.out.println("  - Monthly payment for as low as Php 799.00");
            System.out.println("  - A pay next month option (deferred billing) is guaranteed");
            System.out.println("\n> Regular User Terms of Service:");
            System.out.println("  - Pay next month option or deferred billing is permissible, given that the");
            System.out.println("    outstanding balance is only on the current month's bill");
            System.out.println("  - An additional 1% of the outstanding bill is added to the next billing period");
            System.out.println("  - Account termination requests will only be processed during the final month");
            System.out.println("    of the subscription term. Upon notice of cancellation, all accrued fees,");
            System.out
                    .println("    unbilled charges, and outstanding balances shall become immediately due and payable");
        }

        System.out.println("================================================================================\n");
    }

    public static void printField(String label, String value) {
        System.out.printf("%-20s: %s%n", label, value);
    }
    
    public void displayInfo() {
         printField("Subscription Name", this.getSubscriptionName());
         printField("Network Bandwidth", String.valueOf(this.getNetworkBandwidth()));
    }
}
