package finalProject;

public enum NetworkBandwidth {
	MBPS_500(1999, "500Mbps - Deluxe? haha"),
	MBPS_300(1499, "300Mbps - Gamer"),
	MBPS_100(1299, "100Mbps - Household"),
	MBPS_50(1199, "50Mbps - Turtle"),
	MBPS_10(799, "10Mbps - 56k Modem");

	private double networkRate;
	private String description;

	NetworkBandwidth(double networkRate, String description) {
		this.networkRate = networkRate;
		this.description = description;
	}

	public double getNetworkRate() {
		return networkRate;
	}
	
	public String getDescription() {
		return description;
	}
}
