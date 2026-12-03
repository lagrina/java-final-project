package finalProject;

public class PremiumUser extends User {

	public PremiumUser(String firstName, String lastName, String userId, String address, Subscription subscription) {
		super(firstName, lastName, userId, address, subscription);
	}
	
	public double getSubscriptionRate() {
		if (getSubscription() == null) {
			return 0;
		}

		double annualRate = (this.subscription.getNetworkBandwidth().getNetworkRate());
		double premiumDiscount = (annualRate * 12) * 0.1;
		return (annualRate * 12) - premiumDiscount;
	}

	@Override
	public String getUserType() {
		return "Premium";
	}

}
