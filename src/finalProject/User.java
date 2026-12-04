package finalProject;

import java.time.LocalDate;
import java.util.LinkedList;
import java.util.Queue;

public abstract class User {

    private String firstName;
    private String lastName;
    private String userID;
    private String address;
    protected Subscription subscription;
    private Queue<Bill> bills = new LinkedList<>();

    public User(String firstName, String lastName, String userID, String address, Subscription subscription) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.userID = userID;
        this.address = address;
        this.subscription = subscription;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Subscription getSubscription() {
        return subscription;
    }

    public void setSubscription(Subscription subscription) {
        this.subscription = subscription;
    }

    public Queue<Bill> getBills() {
        return bills;
    }

    public void setBills(Queue<Bill> bills) {
        this.bills = bills;
    }

    public void addBill(Bill bill) {
        bills.offer(bill);
    }

    public int getTotalBills() {
        return bills.size();
    }

    public double getTotalAmountDue() {
        double total = 0;
        for (Bill bill : bills) {
            total += bill.getOutstandingBalance();
        }
        return total;
    }

    public String getFullName() {
        return this.firstName + " " + this.lastName;
    }

    public abstract String getUserType();

    public abstract double getSubscriptionRate();
	
	public double settleOldBills(double paymentAmount, LocalDate paymentDate) {
		double remaining = paymentAmount;

		for (Bill bill : bills) {
			if (remaining <= 0) {
				break;
			}

			if (bill.getOutstandingBalance() > 0) {
				double applied = bill.applyPayment(remaining, paymentDate);
				remaining -= applied;

				if (bill.isPaid()) {
					System.out.printf("%s fully paid (Settled PHP %.2f).%n", bill.getBillId(), applied);
				} else {
					System.out.printf("Partial payment of PHP %.2f toward %s (Remaining Balance: PHP %.2f).%n",
							applied, bill.getBillId(), bill.getOutstandingBalance());
				}
			}
		}
		return remaining;
	}

    public void displayInfo() {
        System.out.println("\n=-=-= User Information =-=-=");
        System.out.println("Full Name: " + getFullName());
        System.out.println("User ID: " + userID);
        System.out.println("Address: " + address);

        if (subscription != null) {
            System.out.println("Subscription: " + subscription.getSubscriptionName());
        } else {
            System.out.println("Subscription: None");
        }

        System.out.println("Bills: ");
        if (bills.isEmpty()) {
            System.out.println("No existing bills.");
        } else {
            for (Bill bill : bills) {
                System.out.printf(" - %s | Total: Php %.2f | Balance: Php %.2f | Due: %s%n",
                        bill.getBillId(), bill.getTotalBill(), bill.getOutstandingBalance(), bill.getDueDate());
            }
        }
    }
}
