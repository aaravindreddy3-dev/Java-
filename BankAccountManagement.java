import java.util.HashMap;
import java.util.Scanner;
class Customer {
    private final int accountNumber;
    private final String name;
    private double balance;

    public Customer(int accountNumber, String name, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount deposited successfully.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            System.out.println("Amount withdrawn successfully.");
        }
    }

    public void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Name: " + name);
        System.out.println("Balance: ₹" + balance);
    }
}

@SuppressWarnings("unused")
 class BankSystem {
    public static void main(String[] args) {
        HashMap<Integer, Customer> accounts = new HashMap<>();
        try (Scanner sc = new Scanner(System.in)) {
            int choice;
            
            do {
                System.out.println("\n==== Bank Menu ====");
                System.out.println("1. Add Customer");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Check Balance");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                
                switch (choice) {
                    case 1:
                        System.out.print("Enter Account Number: ");
                        int accNo = sc.nextInt();
                        if (accounts.containsKey(accNo)) {
                            System.out.println("Account number already exists!");
                            break;
                        }
                        sc.nextLine(); // consume newline
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Initial Balance: ");
                        double balance = sc.nextDouble();
                        Customer c = new Customer(accNo, name, balance);
                        accounts.put(accNo, c);
                        System.out.println("Customer added successfully.");
                        break;
                        
                    case 2:
                        System.out.print("Enter Account Number: ");
                        accNo = sc.nextInt();
                        Customer customer = accounts.get(accNo);
                        if (customer != null) {
                            System.out.print("Enter amount to deposit: ");
                            double amount = sc.nextDouble();
                            customer.deposit(amount);
                        } else {
                            System.out.println("Account not found.");
                        }
                        break;
                        
                    case 3:
                        System.out.print("Enter Account Number: ");
                        accNo = sc.nextInt();
                        customer = accounts.get(accNo);
                        if (customer != null) {
                            System.out.print("Enter amount to withdraw: ");
                            double amount = sc.nextDouble();
                            customer.withdraw(amount);
                        } else {
                            System.out.println("Account not found.");
                        }
                        break;
                        
                    case 4:
                        System.out.print("Enter Account Number: ");
                        accNo = sc.nextInt();
                        customer = accounts.get(accNo);
                        if (customer != null) {
                            customer.displayBalance();
                        } else {
                            System.out.println("Account not found.");
                        }
                        break;
                        
                    case 5:
                        System.out.println("Thank you for using the bank system.");
                        System.exit(0);
                        
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
                
            } while (choice != 5);
        }
    }
}
