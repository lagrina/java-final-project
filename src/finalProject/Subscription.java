package finalProject;

public class Subscription {

    public Subscription() {
    }

   // displays user benefits based on whether the user is Premium or Regular
    public void displayInfo(User user) {
        System.out.println("\n================================================================================");
        if (user instanceof PremiumUser) {
            displayPremiumInfo();
        } else if (user instanceof RegularUser) {
            displayRegularInfo();
        }
        System.out.println("================================================================================\n");
    }

    public void displayPremiumInfo() {
        System.out.println("PREMIUM SUBSCRIPTION");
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
    }

    public void displayRegularInfo() {
        System.out.println("REGULAR SUBSCRIPTION");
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
        System.out.println("    unbilled charges, and outstanding balances shall become immediately due and payable");
    }
}

