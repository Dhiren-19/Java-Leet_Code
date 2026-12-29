package Bankprg;
import java.util.Scanner;

public class BankProgram {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		//Variables
		double Balance = 0;
		double deposit;
		double withdraw;
		int choice;
		String cont = "y";
		
		if(Balance == 0) {
			System.out.println("First deposit the balance amount: ");
			Balance = sc.nextDouble();//Get and process user choice

		}

			while(cont.equalsIgnoreCase("Y")) {
				//Display menu
				System.out.println("Banking Program");
				System.out.println("1. Show balance");
				System.out.println("2. Deposit");
				System.out.println("3.Withdraw");
				System.out.println("4.Exit");
				
				System.out.println("Enter the choice 1-4: ");
				choice = sc.nextInt();
				
				//Switch case
				switch(choice) {
					case 1:
						showBalance(Balance);
						break;
					case 2:
						System.out.println("Enter the amount to be withdrawn: ");
						withdraw = sc.nextDouble();
						Balance = withdraw(Balance, withdraw);
						break;
					case 3:
						System.out.println("Enter the amount to be deposited: ");
						deposit = sc.nextDouble();
						Balance = deposit(Balance, deposit);
						break;
					case 4:
						System.out.println("Exiting the system");
						cont = "n";
						break;
					default:
						System.out.println("Enter a valid option");
						break;
				}
				
				System.out.println("Do you want to continue? (y/n): ");
				cont = sc.next();
				if(cont.equalsIgnoreCase("n")) {
					System.out.println("Exiting the system...");
				}
			}
		
		sc.close();
	}
	
	// showBalance()
	static void showBalance(double b) {
		System.out.println("Your Balance is : " +b);
	}
	
	// withdraw()
	static double withdraw(double b, double w) {
		double result = b-w;
		if(result<0) {
			System.out.println("Insufficient balance");
		}
		else {
			System.out.println("Withdrawn successfully");
		}
		return b-w;
	}
	
	// deposit()
	static double deposit(double b, double d) {
		double result = b+d;
		System.out.println("Deposited successfully!");
		return result;
	}

}
