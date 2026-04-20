package ATM_Simulator;
import java.util.Scanner;
public class ATMSimulator {
	

		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        int balance = 1000;
		        int pin = 1234; // Default PIN
		        int enteredPin;
		        int choice, amount;

		        // PIN Authentication
		        System.out.print("Enter your 4-digit PIN: ");
		        enteredPin = sc.nextInt();

		        if (enteredPin != pin) {
		            System.out.println("Incorrect PIN! Access Denied.");
		        
		        }

		        System.out.println("Login Successful!");

		        while (true) {
		            System.out.println("\n===== ATM MENU =====");
		            System.out.println("1. Check Balance");
		            System.out.println("2. Deposit");
		            System.out.println("3. Withdraw");
		            System.out.println("4. Exit");
		            System.out.print("Enter your choice: ");

		            choice = sc.nextInt();

		            switch (choice) {
		                case 1:
		                    System.out.println("Current Balance: ₹" + balance);
		                    break;

		                case 2:
		                    System.out.print("Enter amount to deposit: ");
		                    amount = sc.nextInt();
		                    if (amount > 0) {
		                        balance += amount;
		                        System.out.println("Amount Deposited Successfully!");
		                    } else {
		                        System.out.println("Invalid amount!");
		                    }
		                    break;

		                case 3:
		                    System.out.print("Enter amount to withdraw: ");
		                    amount = sc.nextInt();
		                    if (amount > 0 && amount <= balance) {
		                        balance -= amount;
		                        System.out.println("Please collect your cash.");
		                    } else {
		                        System.out.println("Insufficient balance or invalid amount!");
		                    }
		                    break;

		                case 4:
		                    System.out.println("Thank you for using ATM!");
		                    sc.close();
		                    System.exit(0);

		                default:
		                    System.out.println("Invalid choice! Try again.");
		            }
		        }
		    }
		}

