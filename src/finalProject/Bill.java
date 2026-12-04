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
	private boolean lateFeeApplied = false;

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

	public double getTotalBill(){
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
	
	public Subscription getSubscription() {
		return subscription;
	}

	public void setSubscription(Subscription subscription) {
		this.subscription = subscription;
	}

	public Discount getDiscount() {
		return discount;
	}

	public void setDiscount(Discount discount) {
		this.discount = discount;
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

	public double calculateTotalBill() {
		boolean isRegular = user.getUserType().equalsIgnoreCase("REGULAR");
		double rate = user.getSubscriptionRate();

		if (isRegular && datePaid != null && dueDate != null && datePaid.isAfter(dueDate)) {
			rate += calculateAdditionalFee();
		}

		double discountAmount = getTotalDiscount();

		return rate - discountAmount;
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

	public double calculateSubtotal(){
		boolean isRegular = user.getUserType().equalsIgnoreCase("REGULAR");
		if(isRegular){
			return user.getSubscriptionRate();
		}
		
		return user.getSubscriptionRate();
	}
	public double calculateAdditionalFee() {
		double baseRate = this.subscription.getNetworkBandwidth().getNetworkRate();
		return baseRate * 0.01;
	}

	public double calculateOutstandingBalance() {
		double remaining = calculateTotalBill() - amountPaid;
		return Math.max(0, remaining);
	}

	public double calculateChange(){
		double change = amountPaid - calculateTotalBill();
		return Math.max(0, change);
	}

	// Automatic due date: 30th of month or end of February (steps back 1 month if cutoff not yet reached)
	// it also identifies if the user's billing history from the previous month has been paid or not
	public static LocalDate getDueDate(User user) {
		LocalDate today = LocalDate.now();
		boolean isEndOfFebruary = (today.getMonth() == Month.FEBRUARY && today.getDayOfMonth() == today.lengthOfMonth());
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

	public double applyPayment(double payment, LocalDate paymentDate) {
		if (payment <= 0 || this.outstandingBalance <= 0) {
			return 0;
		}

		// Apply 1% late fee once if Regular user pays after dueDate
		boolean isRegular = this.user.getUserType().equalsIgnoreCase("REGULAR");
		if (!lateFeeApplied && isRegular && paymentDate != null && this.dueDate != null && paymentDate.isAfter(this.dueDate)) {
			double lateFee = calculateAdditionalFee();
			this.totalBill += lateFee;
			this.outstandingBalance += lateFee;
			this.lateFeeApplied = true;
			System.out.printf("Late payment detected for %s! Added 1%% late fee: Php %.2f (New Total: Php %.2f)%n",
					this.billId, lateFee, this.totalBill);
		}

		double applied = Math.min(payment, this.outstandingBalance);
		this.amountPaid += applied;
		this.outstandingBalance = Math.max(0, this.totalBill - this.amountPaid);

		if (this.outstandingBalance == 0) {
			this.isPaid = true;
			this.datePaid = paymentDate;
		}

		return applied;
	}

	public void displayInfo() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		System.out.println("\n=-=-=-=-= Bill Information =-=-=-=-=");
		Main.printField("Bill ID", billId);
		Main.printField("Discount Type", discount.getDescription());
		Main.printField("User Discount Rate", String.format("%.1f%%",discount.getDiscountRate()*100));
		Main.printField("Subtotal", String.format("Php %.2f", this.calculateSubtotal()));
		Main.printField("Less Discount", String.format("Php %.2f", this.getTotalDiscount()));
		System.out.println("----------------------------------------------------------------------");
		Main.printField("Net Total Bill", String.format("Php %.2f", this.calculateTotalBill()));
		Main.printField("Due Date ", getDueDate() != null ? getDueDate().format(formatter) : "Due date not available.");
	}
}
