package finalProject;

import java.util.LinkedList;
import java.util.UUID;

public class AnnualServiceRevenue {
	// Fields
	private String revenueId;
	private LinkedList<Bill> bills;
	private int targetYear;

	// Constructor
	public AnnualServiceRevenue(int targetYear) {
		this.targetYear = targetYear;
		this.bills = new LinkedList<>();
		this.revenueId = generateID();
	}

	// Getters
	public String getRevenueId() {
		return revenueId;
	}

	public LinkedList<Bill> getBills() {
		return bills;
	}

	public int getTargetYear() {
		return targetYear;
	}

	// Setters
	public void setRevenueId(String revenueId) {
		this.revenueId = revenueId;
	}

	public void setBills(LinkedList<Bill> bills) {
		this.bills = bills;
	}

	public void setTargetYear(int targetYear) {
		this.targetYear = targetYear;
	}

	// add the bill only when its paid date matches this year
	public void addBill(Bill bill) {
		if (bill.getDatePaid() != null && bill.getDatePaid().getYear() == targetYear) {
			bills.add(bill);
		}
	}

	// Calculate the total revenue for the year
	public double calculateTotalRevenue() {
		double total = 0.0;

		for (Bill bill : bills) {
			total += bill.getTotalBill();
		}

		return total;
	}

	// Calculate revenue for a month number from 1 to 12
	public double calculateMonthlyRevenue(int monthNumber) {
		double total = 0.0;

		if (monthNumber >= 1 && monthNumber <= 12) {
			for (Bill bill : bills) {
				if (bill.getDatePaid().getMonthValue() == monthNumber) {
					total += bill.getTotalBill();
				}
			}
		}

		return total;
	}

	// Display the annual revenue summary
    public void displayAnnualServiceRevenue() {
		System.out.println("\n=== Annual Service Revenue ===");
		System.out.println("Revenue ID: " + revenueId);
		System.out.println("Year: " + targetYear);
		System.out.println("Bills counted: " + bills.size());
		System.out.printf("Total revenue: PHP %.2f%n", calculateTotalRevenue());
	}

	// Generate a revenue ID
	public static String generateID() {
		UUID uuid = UUID.randomUUID();
		return uuid.toString().toUpperCase().substring(23, 29);
	}
}
