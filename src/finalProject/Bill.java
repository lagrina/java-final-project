package finalProject;

import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;

public class Bill {
	private String billId;
	private User user;
	private Subscription subscription;
	private Discount discount;
	private double totalBill;
	private double amountPaid;
	private double outstandingBalance;
	private boolean isPaid;
	private LocalDate datePaid;
	private LocalDate dueDate;

	public Bill(String billId, Discount discount, User user, double amountPaid, LocalDate dueDate, LocalDate datePaid) {
		this.billId = billId;
		this.discount = discount;
		this.user = user;
		this.subscription = user.getSubscription();
		this.amountPaid = amountPaid;
		this.dueDate = dueDate;
		this.datePaid = datePaid;
		this.totalBill = calculateTotalBill();
		this.outstandingBalance = calculateOutstandingBalance();
		this.isPaid = (this.outstandingBalance <= 0);
	}

	public double getTotalBill() {
		return this.totalBill;
	}

	public void setTotalBill(double totalBill) {
		this.totalBill = totalBill;
	}

	public String getBillId() {
		return billId;
	}

	public void setBillId(String billId) {
		this.billId = billId;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public double getAmountPaid() {
		return amountPaid;
	}

	public void setAmountPaid(double amountPaid) {
		this.amountPaid = amountPaid;
		this.outstandingBalance = calculateOutstandingBalance();
		this.isPaid = (this.outstandingBalance <= 0);
	}

	public double getOutstandingBalance() {
		return outstandingBalance;
	}

	public void setOutstandingBalance(double outstandingBalance) {
		this.outstandingBalance = outstandingBalance;
	}

	public boolean isPaid() {
		return isPaid;
	}

	public void setPaid(boolean isPaid) {
		this.isPaid = isPaid;
	}

	public LocalDate getDatePaid() {
		return datePaid;
	}

	public void setDatePaid(LocalDate datePaid) {
		this.datePaid = datePaid;
	}

	public LocalDate getDueDate() {
		return dueDate;
	}

	public void setDueDate(LocalDate dueDate) {
		this.dueDate = dueDate;
	}

	private double calculateTotalBill() {
		boolean isRegular = user.getUserType().equalsIgnoreCase("REGULAR");
		double rate = isRegular
				? subscription.getNetworkBandwidth().getNetworkRate()
				: user.getSubscriptionRate();

		if (isRegular && datePaid != null && dueDate != null && datePaid.isAfter(dueDate)) {
			rate += calculateAdditionalFee();
		}

		double discountRate = switch (discount) {
			case PWD, SENIORCITIZEN -> 0.20;
			case SEASONALREGULARDISCOUNT -> 0.05;
			case SEASONALPREMIUMDISCOUNT -> 0.10;
			default -> 0.0;
		};

		return rate - (rate * discountRate);
	}

	public double getTotalDiscount() {
		double rate = this.subscription.getNetworkBandwidth().getNetworkRate();

		return rate * switch (this.discount) {
			case PWD, SENIORCITIZEN -> 0.20;
			case SEASONALREGULARDISCOUNT -> 0.05;
			case SEASONALPREMIUMDISCOUNT -> 0.10;
			default -> 0.0;
		};
	}

	public double calculateAdditionalFee() {
		double baseRate = this.subscription.getNetworkBandwidth().getNetworkRate();
		return baseRate * 0.01;
	}

	public double calculateOutstandingBalance() {
		double remaining = calculateTotalBill() - amountPaid;
		return Math.max(0, remaining);
	}

	// Automatic due date: 30th of month or end of February (steps back 1 month if
	// cutoff not yet reached)
	// it also identifies if the user's billing history from the previous month has
	// been paid or not
	public static LocalDate getDueDate(User user) {
		LocalDate today = LocalDate.now();
		boolean isEndOfFebruary = (today.getMonth() == Month.FEBRUARY
				&& today.getDayOfMonth() == today.lengthOfMonth());
		boolean isCurrentMonthCutOff = (today.getDayOfMonth() >= 30) || isEndOfFebruary;
		LocalDate currentCutOff = (today.getMonth() == Month.FEBRUARY)
				? today.withDayOfMonth(today.lengthOfMonth())
				: today.withDayOfMonth(30);
		LocalDate previousMonth = today.minusMonths(1);
		LocalDate previousCutOff = (previousMonth.getMonth() == Month.FEBRUARY)
				? previousMonth.withDayOfMonth(previousMonth.lengthOfMonth())
				: previousMonth.withDayOfMonth(30);

		if (isCurrentMonthCutOff) {
			return currentCutOff;
		}

		boolean hasPreviousMonthBill = false;
		for (Bill existingBills : user.getBills()) {
			if (previousCutOff.equals(existingBills.getDueDate())) {
				hasPreviousMonthBill = true;
				break;
			}
		}
		return hasPreviousMonthBill ? currentCutOff : previousCutOff;
	}

	public void displayInfo() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		System.out.println("Bill ID: " + this.billId);
		System.out.println("Customer: " + user.getFullName() + " (" + user.getUserID() + ")");
		System.out.println("Discount Type: " + this.discount.getDescription());
		System.out.println("Discount Rate: " + this.discount.getDiscountRate());
		System.out.printf("Net Total Bill: Php %.2f%n", this.calculateAdditionalFee());
		System.out.printf("Amount Paid: Php %.2f%n", this.amountPaid);
		System.out.printf("Outstanding Balance: Php %.2f%n", this.outstandingBalance);
		System.out.println("Status: " + (this.isPaid ? "PAID" : "UNPAID"));
		System.out.println("Due Date: " + this.dueDate.format(formatter));
		if (this.datePaid != null) {
			System.out.println("Date Paid: " + this.datePaid.format(formatter));
		}
	}
}
