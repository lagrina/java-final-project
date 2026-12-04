# ISP Billing System

A console-based billing system for an internet service provider, written in Java as an Object-Oriented Programming final project. It manages customers, their internet subscriptions, monthly and annual bills, discounts, and yearly revenue reports.

> Package: `finalProject` · Language: Java · Interface: command line

---

## Table of Contents

- [Features](#features)
- [Plans and Rates](#plans-and-rates)
- [Billing Rules](#billing-rules)
- [Project Structure](#project-structure)
- [Class Diagram](#class-diagram)
- [OOP Concepts Used](#oop-concepts-used)
- [Getting Started](#getting-started)
- [Usage](#usage)
- [Known Limitations](#known-limitations)
- [Authors](#authors)

---

## Features

**User management**
- Add a new Premium or Regular user together with their subscription
- List users, or browse the user directory in registration order, alphabetically by last name, or grouped by account type
- Look up a user by **User ID or last name**
- View a user's subscription details
- Delete a user (with confirmation)
- Duplicate names are rejected when registering

**Billing**
- Generate a bill for a user, with automatic due-date computation
- Choose a discount (PWD, Senior Citizen, seasonal, or none)
- View all bills of a user, including amount paid, change, outstanding balance, and PAID/UNPAID status
- Billing is blocked when a user's outstanding balance exceeds their subscription rate

**Plans and subscriptions**
- View the available plans and rates
- View every user's subscription together with the benefits and terms of service for their account type

**Annual service revenue**
- Pick a year from the years that have paid bills
- See the total revenue for that year, with an optional month-by-month breakdown

---

## Plans and Rates

| Plan | Speed | Package | Monthly Rate |
|------|-------|---------|--------------|
| `MBPS_500` | 500 Mbps | Deluxe | Php 1,999 |
| `MBPS_300` | 300 Mbps | Gamer | Php 1,499 |
| `MBPS_100` | 100 Mbps | Household | Php 1,299 |
| `MBPS_50`  | 50 Mbps  | Turtle | Php 1,199 |
| `MBPS_10`  | 10 Mbps  | 56k Modem | Php 799 |

---

## Billing Rules

### Account types

| | Regular User | Premium User |
|---|---|---|
| Payment | Postpaid, monthly | Prepaid, one payment for 12 months |
| Base rate | The plan's monthly rate | `(monthly rate × 12)` minus 10% |
| Late payment | 1% of the plan's monthly rate is added when the bill is paid after its due date | Not applicable |
| Deferred billing | "Pay next month" is allowed if the balance is only for the current month | No monthly payments |
| Refunds | n/a | No refunds on prepayment |

### Discounts

| Discount | Rate |
|----------|------|
| PWD | 20% |
| Senior Citizen | 20% |
| Seasonal (Regular) | 5% |
| Seasonal (Premium) | 10% |
| Not available | 0% |

### Due dates

Bills are due on the **30th of the month** (the last day of the month in February). If the cutoff for the current month has not been reached and the previous month has no bill yet, the previous month's cutoff is used.

### Bill status

A bill is marked **PAID** once its outstanding balance reaches zero. Any overpayment is shown as **change**.

### Revenue

Annual revenue counts a bill in the year of its **date paid**, and sums the total of each counted bill.

---

## Project Structure

```
.
├── src/
│   └── finalProject/
│       ├── Main.java                  # Console menus and program entry point
│       ├── User.java                  # Abstract base class for customers
│       ├── RegularUser.java           # Postpaid monthly customer
│       ├── PremiumUser.java           # Prepaid annual customer
│       ├── Subscription.java          # A user's plan and subscription info
│       ├── NetworkBandwidth.java      # Enum of plans and rates
│       ├── Bill.java                  # Bill computation and display
│       ├── Discount.java              # Enum of discount types
│       └── AnnualServiceRevenue.java  # Yearly and monthly revenue summary
└── README.md
```

---

## Class Diagram

```mermaid
classDiagram
    direction LR

    class User {
        <<abstract>>
        -String firstName
        -String lastName
        -String userID
        -String address
        #Subscription subscription
        -Queue~Bill~ bills
        +addBill(Bill) void
        +getTotalBills() int
        +getTotalAmountDue() double
        +getFullName() String
        +getUserType()* String
        +getSubscriptionRate()* double
        +displayInfo() void
    }

    class RegularUser {
        +getUserType() String
        +getSubscriptionRate() double
        +displayInfo() void
    }

    class PremiumUser {
        +getUserType() String
        +getSubscriptionRate() double
    }

    class Subscription {
        -String subscriptionName
        -NetworkBandwidth networkBandwidth
        -User user
        +displayInfo(String subscriptionType) void
        +displayInfo() void
        +printField(String, String)$ void
    }

    class NetworkBandwidth {
        <<enumeration>>
        MBPS_500
        MBPS_300
        MBPS_100
        MBPS_50
        MBPS_10
        -double networkRate
        -String description
    }

    class Bill {
        -String billId
        -User user
        -Subscription subscription
        -Discount discount
        -double totalBill
        -double amountPaid
        -double outstandingBalance
        -boolean isPaid
        -LocalDate datePaid
        -LocalDate dueDate
        +calculateTotalBill() double
        +getTotalDiscount() double
        +calculateAdditionalFee() double
        +calculateOutstandingBalance() double
        +calculateChange() double
        +getDueDate(User)$ LocalDate
        +displayInfo() void
    }

    class Discount {
        <<enumeration>>
        PWD
        SENIORCITIZEN
        SEASONALREGULARDISCOUNT
        SEASONALPREMIUMDISCOUNT
        NOTAVAILABLE
        -String description
        -double discountRate
    }

    class AnnualServiceRevenue {
        -String revenueId
        -LinkedList~Bill~ bills
        -int targetYear
        +addBill(Bill) void
        +calculateTotalRevenue() double
        +calculateMonthlyRevenue(int) double
        +displayAnnualServiceRevenue() void
        +generateID()$ String
    }

    RegularUser --|> User
    PremiumUser --|> User
    User "1" -- "1" Subscription : subscribes to
    User "1" -- "0..*" Bill : is billed through
    Subscription --> "1" NetworkBandwidth : uses plan
    Bill --> "1" Subscription : bills for
    Bill --> "1" Discount : applies
    AnnualServiceRevenue o--> "0..*" Bill : summarizes
```

---

## OOP Concepts Used

- **Inheritance**: `RegularUser` and `PremiumUser` extend the abstract `User`.
- **Abstraction**: `User` declares the abstract methods `getUserType()` and `getSubscriptionRate()`.
- **Polymorphism**: `Bill` and `Main` work with `User` references. Rates and display output change depending on the actual account type.
- **Encapsulation**: Fields are private (or protected), exposed through getters and setters.
- **Enums with state**: `NetworkBandwidth` and `Discount` carry their own rates and descriptions.
- **Association and aggregation**: Users, subscriptions, bills, and the revenue summary reference each other as shown in the diagram.
- **Collections**: `LinkedList` and `Queue` store users and bills, and `Comparator`s drive the directory sorting.

---

## Getting Started

### Requirements

- **JDK 14 or newer**. The code uses switch expressions.

### Compile and run

From the repository root:

```bash
# compile
javac -d out src/finalProject/*.java

# run
java -cp out finalProject.Main
```

You can also import the project into Eclipse or IntelliJ IDEA, mark `src` as the source folder, and run `finalProject.Main`.

---

## Usage

The program is menu-driven. Type the number of an option and press Enter.

```
1. User Management
2. Billing Options
3. View Plans and Rate
4. View User Subscription and Benefits
5. View Annual Service Revenue
0. Exit
```

**Typical flow**

1. Open **User Management** and add a user. Pick the account type, enter the name and address, and choose a plan. A User ID and subscription ID are generated automatically.
2. Open **Billing Options** and choose **Generate new bill**. Look up the user by ID or last name, pick a discount, then enter the amount paid and the payment date (`dd/MM/yyyy`).
3. Use **Display bills for a user** to review the bill history.
4. Open **View Annual Service Revenue** to see the totals per year and per month.

> Addresses are saved as `Barangay, Town, Iloilo`. The province is fixed in `Main.java`.

---

## Known Limitations

- **No persistence.** All data lives in memory and is lost when the program exits.
- **Discounts use the monthly rate.** `Bill.getTotalDiscount()` applies the discount percentage to the plan's monthly rate, including for Premium bills, whose base rate is annual.
- **Unused methods.** `Main.payBill()`, `Main.displayBillsByDate()`, and `Main.sortUsersByOutstandingBalance()` exist but are not reachable from the menus yet.
- **Stub methods.** `Discount.getTotalDiscount()` and `Discount.displayInfo()` are placeholders.
- Province is hardcoded to Iloilo.

---

## Authors

<!-- Replace with your team's names and GitHub profiles -->
- Name 1 ([@username](https://github.com/username))
- Name 2 ([@username](https://github.com/username))

---

## License

<!-- Add a license if you want one, e.g. MIT. Otherwise delete this section. -->
This project was made for educational purposes.
