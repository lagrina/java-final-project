package finalProject;

import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;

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
                switch (readInt("Select an option: ", 0, 5)) {
                    case 1 ->
                        manageUsers();
                    case 2 ->
                        showBillingMenu();
                    case 3 ->
                        showPlans();
                    case 4 ->
                        showSubscription();
                    case 5 ->
                        showAnnualRevenue();
                    case 0 -> {
                        running = false;
                        System.out.println("Exiting...");
                    }
                }
            } catch (Exception e) {
                System.out.println("Invalid input, try again!");
            }
        }
    }

    public static void displayMenu() {
        System.out.println("\n=-=-=-=-=- Main Menu -=-=-=-=-=");
        System.out.println("1. User Management");
        System.out.println("2. Billing Options");
        System.out.println("3. View Plans and Rate");
        System.out.println("4. View User Subscription and Benefits");
        System.out.println("5. View Annual Service Revenue");
        System.out.println("0. Exit");
    }

	// =========================== user management ===========================
    public static void manageUsers() {
        while (true) {
            System.out.println("\n=== User Management ===");
            System.out.println("1. Add new user and subscription");
            System.out.println("2. List users");
            System.out.println("3. View user directory");
            System.out.println("4. Sort users by outstanding balance (highest to lowest)");
            System.out.println("5. Fetch user info");
            System.out.println("6. Show user subscription");
            System.out.println("7. Delete existing user");
            System.out.println("0. Back to main menu");
    // =========================== user management ===========================
    public static void manageUsers() {
        while (true) {
            System.out.println("\n=== User Management ===");
            System.out.println("1. Add new user and subscription");
            System.out.println("2. List users");
            System.out.println("3. View user directory");
            System.out.println("4. Fetch user info");
            System.out.println("5. Show user subscription");
            System.out.println("6. Delete existing user");
            System.out.println("0. Back to main menu");

            switch (readChoice("Select choice: ", 0, 7)) {
                case 1 ->
                    createUser();
                case 2 ->
                    displayUsers();
                case 3 ->
                    displayUserDirectory();
                case 4 ->
                    sortUsersByOutstandingBalance();
                case 5 ->
                    displayUserDetails();
                case 6 ->
                    displayUserSubscription();
                case 7 ->
                    deleteUser();
                case 0 -> {
                    return;
                }
            }
        }
    }
            switch (readInt("Select choice: ", 0, 6)) {
                case 1 ->
                    createUser();
                case 2 ->
                    displayUsers();
                case 3 ->
                    displayUserDirectory();
                case 4 ->
                    displayUserDetails();
                case 5 ->
                    displayUserSubscription();
                case 6 ->
                    deleteUser();
                case 0 -> {
                    return;
                }
            }
        }
    }

	public static void createUser() {
		System.out.println("Add new user:");

        System.out.println("1. Premium");
        System.out.println("2. Regular");
        int userType = readInt("Select user type: ", 1, 2);

        System.out.println("\n=-=-= User Information =-=-=");

		String firstName = readNonBlank("First name: ");
		String lastName = readNonBlank("Last name: ");
		String barangay = readNonBlank("Barangay: ");
		String town = readNonBlank("Town: ");

        System.out.println("\n=-=-= Subscription Plans =-=-=");
        displayPlans();

        int bandwidth = readInt("Select plan: ", 1, 5);

        NetworkBandwidth bandwidthChoice = NetworkBandwidth.values()[bandwidth - 1];

        String userID = generateID("USER");
        String subscriptionID = generateID("SUB");

        Subscription subscription = new Subscription(subscriptionID, bandwidthChoice);

        switch (userType) {
            case 1 ->
                users.add(new PremiumUser(firstName, lastName, userID, barangay + ", " + town + ", " + PROVINCE,
                        subscription));
            case 2 ->
                users.add(new RegularUser(firstName, lastName, userID, barangay + ", " + town + ", " + PROVINCE,
                        subscription));
        }

        System.out.println("\nSuccessfully added: ");
        printField("Name", firstName + " " + lastName);
        printField("User ID", userID);
        printField("Address", barangay + ", " + town + ", " + PROVINCE);
        subscription.displayInfo();

        System.out.println("New " + (userType == 1 ? "Premium" : "Regular") + " User added Successfully!");
        System.out.print("Press enter to return to user menu...");
        input.nextLine();
    }

    public static void displayUsers() {
        System.out.println();
        if (users.isEmpty()) {
            System.out.println("User is empty, please add a user.");
            return;
        } else {
            System.out.println("=-=-= Users List =-=-=");

            int counter = 1;

            for (User user : users) {
                System.out.println(counter + ". " + user.getUserID() + " (" + user.getFullName() + ")");
                counter++;
            }
            System.out.println("Press enter to return to the menu.");
            input.nextLine();
        }
    }

    public static void displayUserDirectory() {

        if (users.isEmpty()) {
            System.out.println("\nNo registered users found.");
            return;
        }

        System.out.println("\n=-=-= User Directory: Registration Order =-=-=");
        displayDirectoryEntries(users, false);

        System.out.println("\n=-=-= Arrange User Directory =-=-=");
        System.out.println("1. By Last Name");
        System.out.println("2. By Account Type");
        System.out.println("0. Return");
        System.out.print("Enter choice: ");

        int choice = input.nextInt();
        input.nextLine();

        if (choice == 0) {
            return;
        }

        LinkedList<User> arrangedUsers = new LinkedList<>(users);

        if (choice == 1) {

            arrangedUsers.sort(
                    Comparator.comparing(User::getLastName, String.CASE_INSENSITIVE_ORDER)
                            .thenComparing(User::getFirstName, String.CASE_INSENSITIVE_ORDER)
            );

            System.out.println("\n=-=-= User Directory: Alphabetical Order =-=-=");
            displayDirectoryEntries(arrangedUsers, true);

        } else if (choice == 2) {

            arrangedUsers.sort(
                    Comparator.<User>comparingInt(user
                            -> user.getUserType().equalsIgnoreCase("Premium") ? 0 : 1
                    ).thenComparing(User::getLastName, String.CASE_INSENSITIVE_ORDER)
            );

            System.out.println("\n=-=-= User Directory: Account Type =-=-=");
            displayDirectoryEntries(arrangedUsers, false);

        } else {
            System.out.println("Invalid choice.");
        }

        System.out.println("\nPress enter to return to main menu...");
        input.nextLine();
    }

    //display user directory
    public static void displayDirectoryEntries(LinkedList<User> directory, boolean lastNameFirst) {

        System.out.printf("%-5s %-15s %-30s %-15s%n",
                "No.", "User ID", "Name", "Account Type");

        System.out.println("-----------------------------------------------------------------------");

        int counter = 1;

        for (User user : directory) {

            String name;

            if (lastNameFirst) {
                name = user.getLastName() + ", " + user.getFirstName();
            } else {
                name = user.getFullName();
            }

            System.out.printf("%-5d %-15s %-30s %-15s%n",
                    counter,
                    user.getUserID(),
                    name,
                    user.getUserType());

			counter++;
		}
	}

	public static void sortUsersByOutstandingBalance() {
		users.sort(
				Comparator.comparingDouble(User::getTotalAmountDue)
				.reversed()
				.thenComparing(User::getLastName, String.CASE_INSENSITIVE_ORDER)
				);

		System.out.println("\nUsers sorted by outstanding balance (highest to lowest):");

		if (users.isEmpty()) {
			System.out.println("No users found.");
		} else {
			for (User user : users) {
				System.out.printf("%s | ID: %s | Outstanding balance: PHP %.2f%n",
						user.getFullName(),
						user.getUserID(),
						user.getTotalAmountDue());
			}
		}
	}
            counter++;
        }
    }

    public static void displayUserDetails() {
        String searchUser = readLine("Enter User ID or last name (type cancel to return): ");

        if (searchUser.equalsIgnoreCase("cancel")) {
            return;
        }

		User selectedUser = linearSearch(users, searchUser);

        if (selectedUser != null) {
            selectedUser.displayInfo();
        } else {
            System.out.println();
            System.out.println("User not found.");
        }
    }

    public static void displayUserSubscription() {
        String searchUser = readLine("Enter User ID or Last Name (type cancel to return): ");

        if (searchUser.equalsIgnoreCase("cancel")) {
            return;
        }

		User selectedUser = linearSearch(users, searchUser);

		if (selectedUser == null) {
			System.out.println();
			System.out.println("User not found.");
			return;
		}

		if (selectedUser.getSubscription() == null) {
			System.out.println();
			System.out.println("User has no active subscription.");
			return;
		}

		System.out.println("User: " + selectedUser.getFullName() + " (" + selectedUser.getUserID() + ")");
		selectedUser.getSubscription().displayInfo();

            System.out.println("Press enter to return to the menu.");
            input.nextLine();
        } else {
            System.out.println();
            System.out.println("User not found.");
        }
    }

	public static void deleteUser() {
		System.out.println();
		String userID = readLine("Enter User ID or Last Name to delete (type cancel to return): ");

		if (userID.equalsIgnoreCase("cancel")) {
			return;
		}

		Iterator<User> iterator = users.iterator();

		while (iterator.hasNext()) {
			User user = iterator.next();

			if (user.getUserID().equalsIgnoreCase(userID) || user.getLastName().equalsIgnoreCase(userID)) {
				boolean confirm = readYesNo("Are you sure you want to delete " + user.getFullName() + " (" + user.getUserID() + ")"
						+ "? (Y/N): ");

				if (confirm) {
					iterator.remove();
					System.out.println("User successfully deleted.");
					return;
				}
			}
		}

		System.out.println("User not found.");
	}

	// =========================== billing options ===========================
	private static void showBillingMenu() {
		while (true) {
			System.out.println("\n=== Billing Options ===");
			System.out.println("1. Generate new bill");
			System.out.println("2. Display bills for a user");
			System.out.println("0. Back");

            switch (readInt("Enter an option: ", 0, 3)) {
                case 1 ->
                    generateBill();
                case 2 ->
                    displayUserBills();
                case 3 ->
                    displayBillsByDate();
                case 0 -> {
                    return;
                }
            }
        }
    }

	public static void generateBill() {
       try {
           String searchUser = readLine("Enter User ID or Last name: ");
           User selectedUser = linearSearch(users, searchUser);

        if (selectedUser == null || selectedUser.getSubscription() == null) {
            System.out.println("User not found or has no subscription.");
            return;
        }

           System.out.println("=-=-=-=-=-= Offered Discounts =-=-=-=-=-=");
           displayDiscounts();
           int discountChoice = readInt("\nSelect discount: ", 1, 5);
           Discount discount = Discount.values()[discountChoice - 1];

        double totalBill = selectedUser.getSubscriptionRate();
        double outstandingBalance = selectedUser.getSubscriptionRate();
        System.out.print("Amount Paid: ");
        double amountPaid = input.nextDouble();
        input.nextLine();

        System.out.println("\n=-=-= Billing Date =-=-=");
        LocalDate dueDate = Bill.getDueDate(selectedUser);
        System.out.print("Date Paid: ");
        LocalDate datePaid = getFormattedDatePaid();
        String billID = generateID("BILL");
        // change bill constructor
        Bill bill = new Bill(billID, discount, selectedUser, amountPaid, dueDate, datePaid);
        selectedUser.addBill(bill);
        System.out.println("Added bill");
        bill.displayInfo();
    }

	public static void displayUserBills() {
		String searchUser = readLine("Enter User ID or Last name: ");
		User selectedUser = linearSearch(users, searchUser);

        if (selectedUser != null) {
            System.out.println(selectedUser.getUserID() + " | " + selectedUser.getFullName());

            if (selectedUser.getBills().isEmpty()) {
                System.out.println("No bills found for this user.");
            } else {
                for (Bill bill : selectedUser.getBills()) {
                    bill.displayInfo();
                }
            }
        } else {
            System.out.println("User not found.");
        }
        getUserResponse();
    }

    public static void displayBillsByDate() {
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
        for (User user : users) {
            for (Bill bill : user.getBills()) {
                if (bill.getDatePaid().getYear() == year) {
                    System.out.println(bill.getBillId() + " (" + user.getFullName() + ")");
                }
            }
        }
    }

	private static void sortUsersByOutstandingBalance() {
		users.sort(
				Comparator.comparingDouble(User::getTotalAmountDue)
				.reversed()
				.thenComparing(User::getLastName, String.CASE_INSENSITIVE_ORDER)
				);

        System.out.println("\nUsers sorted by outstanding balance (highest to lowest):");

        if (users.isEmpty()) {
            System.out.println("No users found.");
        } else {
            for (User user : users) {
                System.out.printf("%s | ID: %s | Outstanding balance: PHP %.2f%n",
                        user.getFullName(),
                        user.getUserID(),
                        user.getTotalAmountDue());
            }
        }
    }

	public static void payBill() {
		String searchUser = readLine("Enter User ID or Last name: ");
		User selectedUser = linearSearch(users, searchUser);

        if (selectedUser != null) {
            for (Bill bill : selectedUser.getBills()) {
                bill.displayInfo();
            }
        } else {
            System.out.println("User not found.");
        }
    }

    public static LocalDate getFormattedDatePaid() {
        DateTimeFormatter inputDate = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String userInput = input.nextLine().trim();

        while (true) {
            try {
                return LocalDate.parse(userInput, inputDate);
            } catch (Exception e) {
                System.out.println("Invalid date format. Please enter date using dd/MM/yyyy format.");
                userInput = readLine("Date Paid: ");
            }
        }
    }

    // =========================== SHOW PLANS ============================
    public static void showPlans() {
        System.out.println("\n=-=-=-=-=-=-=-=-= Plans and Rate =-=-=-=-=-=-=-=-=");
        System.out.printf("%-10s %-15s %-30s %-15s%n",
                "Plan", "Speed", "Package", "Rate");
        System.out.println("---------------------------------------------------------------------------");

        for (NetworkBandwidth bandwidth : NetworkBandwidth.values()) {
            String[] details = bandwidth.getDescription().split(" -", 2);
            System.out.printf("%-10s %-15s %-30s Php %,-12.2f%n",
                    bandwidth.name(),
                    details[0].trim(),
                    details[1].trim(),
                    bandwidth.getNetworkRate());
        }
        System.out.print("\nPress enter to return to main menu...");
        input.nextLine();
    }

    // ============ show subscription ==============
    public static void showSubscription() {

        System.out.println("\n=-=-= User Subscriptions =-=-=");

        if (users.isEmpty()) {
            System.out.println("\nNo registered users found, please add a user.");
        } else {
            for (User user : users) {
                System.out.println("");
                System.out.println("\n=-=-= User Information =-=-=");
                System.out.println("Name: " + user.getFullName());
                System.out.println("User ID: " + user.getUserID());
                System.out.println("User Type: " + user.getUserType());

                Subscription subscription = user.getSubscription();

                if (subscription != null) {
                    System.out.println("\n=-=-= Subscription Details =-=-=");
                    subscription.displayInfo();
                    subscription.displayInfo(user.getUserType());
                } else {
                    System.out.println("No active subscription.");
                }

                System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
            }
        }

        System.out.print("\nPress enter to return to main menu...");
        input.nextLine();
    }
    // =========================== SHOW ANNUAL REVENUE ============================

    public static void showAnnualRevenue() {
        String[] months = {
            "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
        };

        while (true) {
            System.out.println("\n=== Annual Service Revenue ===");
            System.out.println("1. View revenue by year");
            System.out.println("0. Return to main menu");

            int choice = readInt("Select an option: ", 0, 1);

            if (choice == 0) {
                return;
            } else {
                LinkedList<Integer> availableYears = new LinkedList<>();

                for (User user : users) {
                    for (Bill bill : user.getBills()) {
                        if (bill.getDatePaid() != null) {
                            int billYear = bill.getDatePaid().getYear();

                            if (!availableYears.contains(billYear)) {
                                availableYears.add(billYear);
                            }
                        }
                    }
                }

                if (availableYears.isEmpty()) {
                    System.out.println("No revenue records found.");
                } else {
                    System.out.println("\n=-=-=- Available years: -=-=-=");
                    System.out.println(availableYears);
                    int year = readInt("\nEnter a year from the list: ", 1, 9999);

                    if (availableYears.contains(year)) {
                        String revenueID = generateID("ASR");
                        AnnualServiceRevenue revenue
                                = new AnnualServiceRevenue(year);
                        revenue.setRevenueId(revenueID);

                        for (User user : users) {
                            for (Bill bill : user.getBills()) {
                                revenue.addBill(bill);
                            }
                        }

                        System.out.println("\nRevenue ID: " + revenueID);
                        System.out.println("Year: " + year);
                        System.out.printf("Annual revenue: PHP %.2f%n",
                                revenue.calculateTotalRevenue());

                        System.out.print(
                                "View a specific month's revenue? (Y/N): "
                        );
                        String answer = input.nextLine().trim();

                        if (answer.equalsIgnoreCase("Y")) {
                            for (int i = 0; i < months.length; i++) {
                                System.out.println((i + 1) + ". " + months[i]);
                            }

                            int month = readInt("\nEnter a month: ", 1, 12);
                            System.out.printf("%s revenue: PHP %.2f%n",
                                    months[month - 1],
                                    revenue.calculateMonthlyRevenue(month));
                        } else if (!answer.equalsIgnoreCase("N")) {
                            System.out.println("Please enter Y or N.");
                        }
                    } else {
                        System.out.println("\nNo revenue records found for " + year + ".");
                    }
                }
            }
        }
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

	public static User linearSearch(LinkedList<User> list, String query) {
		for (User user : list) {
			if (user.getUserID().equalsIgnoreCase(query)
					|| user.getLastName().equalsIgnoreCase(query)) {

				return user;
			}
		}

		return null;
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
	
	// ================== Helper methods for user inputs ==============
	public static String readLine(String prompt) {
		System.out.print(prompt);
		try {
			return input.nextLine().trim();
		} catch (NoSuchElementException e) {
			System.out.println("\nInput closed!");
			System.exit(0);
			return "";
		}
	}

    public static int readInt(String prompt, int min, int max) {

        while (true) {
            String line = readLine(prompt);

            if (line.isEmpty()) {
                continue;
            }

            try {
                int value = Integer.parseInt(line);

                if (value < min || value > max) {
                    System.out.println("Please enter a number between " + min + " and " + max + ".");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    public static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount.");
            }
        }
    }

    // FIELD MUST NOT BE EMPTY.
    public static String readNonBlank(String prompt) {
        while (true) {
            String line = readLine(prompt);
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("This field cannot be empty.");
        }
    }

    public static boolean readYesNo(String prompt) {
        while (true) {
            String line = readLine(prompt);
            if (line.equalsIgnoreCase("Y")) {
                return true;
            }
            if (line.equalsIgnoreCase("N")) {
                return false;
            }
            System.out.println("Invalid input. Please enter Y or N!");
        }
    }

    public static void printField(String label, String value) {
        System.out.printf("%-20s: %s%n", label, value);
    }
}
