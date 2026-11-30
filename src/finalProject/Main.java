package finalProject;

import java.util.*;
import java.time.*;

public class Main {
	public static final Scanner input = new Scanner(System.in);
	public static final LinkedList<User> users = new LinkedList<>();
	public static final String PROVINCE = "Iloilo";
	public static LocalDate date;

	public static void main(String[] args) {
		boolean running = true;

		while (running) {
			try {
				displayMenu();
				System.out.print("Choose an option: ");
				switch (input.nextInt()) {
					case 1 -> manageUsers(); // FINISHED
					case 2 -> showBillingMenu(); // IN PROGRESS
					case 3 -> showPlans(); // NOT STARTED
					case 4 -> showSubscription(); // NOT STARTED
					case 5 -> showAnnualRevenue(); // NOT STARTED
					case 0 -> running = false;
					default -> System.out.println("Invalid choice, try again!");
				}

			} catch (Exception e) {
				System.out.println("Invalid input, try again!");
				input.nextLine();
			}
		}
	}

	public static void displayMenu() {
		System.out.println();
		System.out.println("1. User Management");
		System.out.println("2. Billing Options");
		System.out.println("3. View plans and rate");
		System.out.println("4. View User Subscription and Benefits");
		System.out.println("5. View Annual Service Revenue");
		System.out.println("0. Exit");
	}

	// =========================== user management ===========================
	public static void manageUsers() {
		clearDisplay();
		System.out.println("\n=== User Management ===");
		System.out.println("1. Add new user and subscription");
		System.out.println("2. List users");
		System.out.println("3. Fetch user info");
		System.out.println("4. Show user subscription");
		System.out.println("5. Delete existing user");
		System.out.println("0. Back to main menu");
		System.out.print("Select choice: ");

		switch (input.nextInt()) {
			case 1:
				createUser();
				break;
			case 2:
				displayUsers();
				break;
			case 3:
				displayUserDetails();
				break;
			case 4:
				displayUserSubscription();
				break;
			case 5:
				deleteUser();
				break;
			case 0:
				return;
			default:
				System.out.println("Invalid choice, try again!");
		}
	}

	public static void createUser() {
		clearDisplay();
		input.nextLine();
		System.out.println("Add user:");

		System.out.println("1. Premium");
		System.out.println("2. Regular");
		System.out.print("Select user type: ");
		int userType = input.nextInt();

		input.nextLine();

		System.out.print("First name: ");
		String firstName = input.nextLine();

		System.out.print("Last name: ");
		String lastName = input.nextLine();

		System.out.println("=-=-= Address =-=-=");

		System.out.print("Barangay: ");
		String barangay = input.nextLine();

		System.out.print("Town: ");
		String town = input.nextLine();

		displayPlans();
		System.out.print("Select plan: ");
		int bandwidth = input.nextInt();

		NetworkBandwidth bandwidthChoice = NetworkBandwidth.values()[bandwidth - 1];

		String userID = generateID("USER");
		String subscriptionID = generateID("SUB");

		Subscription subscription = new Subscription(subscriptionID, bandwidthChoice);

		switch (userType) {
			case 1 -> users.add(new PremiumUser(firstName, lastName, userID, barangay + ", " + town + ", " + PROVINCE,
					subscription));
			case 2 -> users.add(new RegularUser(firstName, lastName, userID, barangay + ", " + town + ", " + PROVINCE,
					subscription));
			default -> System.out.println("Invalid choice, try again.");
		}

		System.out.println("\nSuccessfully added: ");
		System.out.println("Name: " + firstName + " " + lastName);
		System.out.println("User ID: " + userID);
		System.out.println("Address: " + barangay + ", " + town + ", " + PROVINCE);
		subscription.displayInfo();

		System.out.print("Press enter to return to main menu...");
		input.nextLine();
		input.nextLine();
	}

	public static void displayUsers() {

		if (users.isEmpty()) {
			System.out.println("User is empty, please add a user.");
			manageUsers();
		} else {
			System.out.println("=-=-= Users List =-=-=");

			int counter = 1;

			for (User user : users) {
				System.out.println(counter + ". " + user.getUserID() + " (" + user.getFullName() + ")");
				counter++;
			}
			System.out.println("Press enter to return to the menu.");
			input.nextLine();
			input.nextLine();
			manageUsers();
		}
	}

	public static void displayUserDetails() {
		input.nextLine();
		System.out.print("Enter User ID or last name (type cancel to return): ");
		String searchUser = input.nextLine();

		if (searchUser.equalsIgnoreCase("cancel")) {
			return;
		} else {
			for (User user : users) {
				if (user.getUserID().equalsIgnoreCase(searchUser) || user.getLastName().equalsIgnoreCase(searchUser)) {
					user.displayInfo();
					return;
				}
			}

			System.out.println("User not found.");
		}
	}

	public static void displayUserSubscription() {
		input.nextLine();
		System.out.print("Enter User ID (type cancel to return): ");
		String userID = input.nextLine();

		if (userID.equalsIgnoreCase("cancel")) {
			return;
		} else {
			for (User user : users) {
				if (user.getUserID().equalsIgnoreCase(userID)) {
					System.out.println("User: " + user.getFullName() + " (" + user.getUserID() + ")");
					user.getSubscription().displayInfo();
					;
					System.out.println("Press enter to return to the menu.");
					input.nextLine();
					return;
				}
			}

			System.out.println("User not found.");
		}
	}

	public static void deleteUser() {
		input.nextLine();
		System.out.println("Enter User ID to delete (type cancel to return):");
		String userID = input.nextLine();

		if (userID.equalsIgnoreCase("cancel")) {
			return;
		}

		Iterator<User> iterator = users.iterator();

		while (iterator.hasNext()) {
			User user = iterator.next();

			if (user.getUserID().equalsIgnoreCase(userID)) {
				System.out.print("Are you sure you want to delete " + user.getFullName() + " (" + user.getUserID() + ")"
						+ "? (Y/N): ");
				String confirm = input.nextLine();

				if (confirm.equalsIgnoreCase("Y")) {
					iterator.remove();
					System.out.println("User successfully deleted.");
				} else {
					System.out.println("Deletion cancelled.");
				}

				return;
			}
		}

		System.out.println("User not found.");
	}

	// =========================== billing options ===========================
	private static void showBillingMenu() {
		System.out.println("\n=== Billing Options ===");
		System.out.println("1. Generate new bill");
		System.out.println("2. Display bills for a user");
		System.out.println("3. Display bills by year");
		System.out.println("4. Mark a bill as paid"); // needs rephrasing
		System.out.println("0. Back");
		System.out.print("Select choice: ");

		switch (input.nextInt()) {
		case 1 -> generateBill();
		case 2 -> displayUserBills();
		case 3 -> displayBillsByDate();
		case 4 -> 
		default -> 
		{
		}
		}
	}

	public static void generateBill() {
		input.nextLine();
		System.out.print("Enter User ID or Last name: ");
		String searchName = input.nextLine();
		User selectedUser = null;

		for (User user : users) {
			if (user.getUserID().equalsIgnoreCase(searchName) || user.getLastName().equalsIgnoreCase(searchName)) {
				selectedUser = user;
				break;
			}
		}

		if (selectedUser == null || selectedUser.getSubscription() == null) {
			System.out.println("User not found or has no subscription.");
			return;
		}

		System.out.println("Select discount:");
		displayDiscounts();

		int discountChoice = input.nextInt();
		input.nextLine();

		if (discountChoice < 1 || discountChoice > Discount.values().length) {
			System.out.println("Invalid discount choice.");
			return;
		}

		System.out.println("=-=-= Due date =-=-=");

		do {
			try {
				System.out.print("Year: ");
				int year = input.nextInt();

				System.out.print("Month: ");
				int month = input.nextInt();

				System.out.print("Day: ");
				int day = input.nextInt();

				date = LocalDate.of(year, month, day);
				break;

			} catch (DateTimeException e) {
				System.out.println("Invalid date, try again");
			}
		} while (true);

		Discount discount = Discount.values()[discountChoice - 1];
		String billID = generateID("BILL");

		Bill bill = new Bill(billID, discount, selectedUser, 1, 1, date);
		selectedUser.addBill(bill);
		System.out.println("Added bill");
		// REFINE~!

	}

	public static void displayUserBills() {
		input.nextLine();
		System.out.print("\nEnter User ID or last name: ");
		String searchUser = input.nextLine();
		boolean found = false;

		for (User user : users) {
			if (user.getLastName().equalsIgnoreCase(searchUser) || user.getUserID().equalsIgnoreCase(searchUser)) {
				found = true;
				System.out.println(user.getUserID() + " | " + user.getFullName());

				if (user.getAddress().isEmpty()) {
					System.out.println("No bills found for this user.");
				} else {
					for (Bill bill : user.getBills()) {
						bill.displayInfo();
					}
				}
			}
			if (!found) {
				System.out.println("User not found.");
			}
		}
		System.out.println("User not found.");
		getUserResponse();
	}

	public static void displayBillsByDate() {
		input.nextLine();
		System.out.println("Enter a year: ");
		int year = input.nextInt();

		for (User user : users) {
			for (Bill bill : user.getBills()) {
				if (bill.getDatePaid().getYear() == year) {
					System.out.println(bill.getBillId() + " (" + user.getFullName() + ")");
				}
			}
		}

	}

	public static void payBill() {
		input.nextLine();
		System.out.print("\nEnter User ID or last name: ");
		String searchUser = input.nextLine();
		boolean found = false;

		for (User user : users) {
			if (user.getLastName().equalsIgnoreCase(searchUser) || user.getUserID().equalsIgnoreCase(searchUser)) {
				found = true;

				if (user.getAddress().isEmpty()) {
					System.out.println("No bills found for this user.");
				} else {
					for (Bill bill : user.getBills()) {
						bill.displayInfo();
					}
				}
			}
			if (!found) {
				System.out.println("User not found.");
			}
		}
	}

	public static void selectBillingOptions() {
		input.nextLine();
	}

	// =========================== SHOW PLANS ============================
	public static void showPlans() {
		for (NetworkBandwidth bandwidth : NetworkBandwidth.values()) {
			System.out.println(
					bandwidth.name() + " - " +
							bandwidth.getDescription() + " - ₱" +
							bandwidth.getNetworkRate());
		}
	}

public static void showSubscription(Scanner input) {
    Subscription subscription = new Subscription();
    boolean inSubscriptionMenu = true;

    while (inSubscriptionMenu) {
        System.out.println("\n=-=-=-=-= Subscription Plans =-=-=-=-=");
        System.out.println("1. Premium User");
        System.out.println("2. Regular User");
        System.out.println("3.  Exit to Main Menu");
        System.out.print("Enter your choice: ");

        if (!input.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number (1-3).");
            input.next(); 
            continue;
        }

        int choice = input.nextInt();
        input.nextLine(); // consume newline

        switch (choice) {
            case 1:
                subscription.displayInfo("premium");
                waitForBackOption(input);
                break;

            case 2:
                subscription.displayInfo("regular");
                waitForBackOption(input);
                break;

            case 3:
                System.out.println("Returning to Main Menu...");
                inSubscriptionMenu = false;
                break;

            default:
                System.out.println("Invalid choice. Please select 1, 2, or 3.");
        }
    }
}

// pause and return to the Premium/Regular selection menu
private static void waitForBackOption(Scanner input) {
    while (true) {
        System.out.println("3. Back to Subscription Selection");
        System.out.print("Enter option: ");

        if (input.hasNextInt() && input.nextInt() == 0) {
            input.nextLine();
            break;
        } else {
            System.out.println("Invalid input. Press 0 to go back.");
            input.nextLine();
        }
    }
}

	public static void showAnnualRevenue() {
		System.out.println("=-=-=-=-= Annual Service Revenue =-=-=-=-=");
		System.out.println("Input a year: ");
	}

	public static boolean getUserResponse() {
		while (true) {
			System.out.print("\nDo you wish to search another user? (Y/N) ");
			String response = input.nextLine().trim();

			if (response.equalsIgnoreCase("Y")) {
				return true;
			} else if (response.equalsIgnoreCase("N")) {
				return false;
			} else {
				System.out.println("Invalid input. Please enter Y or N.");
			}
		}
	}

	// UUID Generator
	public static String generateID(String prefix) {
		UUID uuid = UUID.randomUUID();
		String generatedID = uuid.toString().toUpperCase().substring(23, 29);

		return prefix + generatedID;
	}

	/*
	 * This linearSearch method can be utilized for any methods that require
	 * searching.
	 * ambot, wala pako kabalo kung paano ni i plastar
	 */
	public static <T> T linearSearch(LinkedList<T> list, String query) {

		for (T item : list) {

			if (item.toString().equalsIgnoreCase(query)) {
				return item;
			}

		}
		return null;
	}

	public static void clearDisplay() {
		for (int i = 0; i < 100; i++) {
			System.out.println();
		}
	}

	public static void displayPlans() {
		int i = 1;
		for (NetworkBandwidth bandwidth : NetworkBandwidth.values()) {
			System.out.println(i + ". " + bandwidth);
			i++;
		}
	}

	public static void displayDiscounts() {
		int i = 1;
		for (Discount discount : Discount.values()) {
			System.out.println(i + ". " + discount);
			i++;
		}
	}
}
