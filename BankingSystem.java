import java.io.*;        
import java.util.*;     

class MinimumBalanceException extends Exception {
    MinimumBalanceException(String msg) {
        super(msg);  
    }
}

class InvalidCIDException extends Exception {
    InvalidCIDException(String msg) {
        super(msg);
    }
}

class Customer {
    int cid;        
    String cname;   
    double amount; 

    Customer(int cid, String cname, double amount) {
        this.cid = cid;
        this.cname = cname;
        this.amount = amount;
    }

    void display() {
        System.out.println("CID: " + cid + ", Name: " + cname + ", Balance: " + amount);
    }
}

public class Main {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Customer> list = new ArrayList<>();

    static void createAccount() {
        try {
            System.out.print("Enter CID (1-20): ");
            int cid = sc.nextInt();
            sc.nextLine(); 

            if (cid < 1 || cid > 20)
                throw new InvalidCIDException("CID must be between 1 and 20");

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Initial Amount: ");
            double amount = sc.nextDouble();

            if (amount < 1000)
                throw new MinimumBalanceException("Minimum balance should be Rs. 1000");

            if (amount <= 0)
                throw new ArithmeticException("Amount must be positive");

            Customer c = new Customer(cid, name, amount);

            list.add(c);

            System.out.println("Account Created Successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void withdraw() {
        try {
            System.out.print("Enter CID: ");
            int cid = sc.nextInt();

            System.out.print("Enter Withdraw Amount: ");
            double wth = sc.nextDouble();

            for (Customer c : list) {

                if (c.cid == cid) {

                    if (wth > c.amount)
                        throw new ArithmeticException("Insufficient Balance");

                    if (wth <= 0)
                        throw new ArithmeticException("Amount must be positive");

                    c.amount -= wth;

                    System.out.println("Withdrawal Successful!");
                    return; 
                }
            }

            System.out.println("Customer not found!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void saveToFile() {
        try {
            FileWriter fw = new FileWriter("customers.txt");

            for (Customer c : list) {
                fw.write(c.cid + "," + c.cname + "," + c.amount + "\n");
            }

            fw.close();

            System.out.println("Data saved to file successfully!");

        } catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        }
    }

    static void displayAll() {

        for (Customer c : list) {
            c.display();
        }
    }

    public static void main(String[] args) {

        int choice; 

        do {
            System.out.println("\n--- Banking System ---");
            System.out.println("1. Create Account");
            System.out.println("2. Withdraw");
            System.out.println("3. Display All");
            System.out.println("4. Save to File");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    createAccount(); 
                    break;

                case 2:
                    withdraw(); 
                    break;

                case 3:
                    displayAll(); 
                    break;

                case 4:
                    saveToFile(); 
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5); 
    }
}
