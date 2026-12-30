package Slot;
import java.util.Scanner;
import java.util.Random;

public class SlotMachineGame {

	public static void main(String[] args) {
		
		// java slot machine
		Scanner sc = new Scanner(System.in);
		
		//variables
		int balance = 100;
		int bet;
		int payout;
		String[] row;
		String choice = "yes";
		//welcome message
		System.out.println("Welcome to java slots");
		System.out.println("Symbols:🤍 🍒 🍉 🍋 🔔 ");
		
		//play if balance>0
		while(balance>0 && choice.equalsIgnoreCase("yes")){
			//enter bet amount
			System.out.println("Current balance: $"+balance);
			System.out.print("Place your bet amount: ");
			if (!sc.hasNextInt()) {
				System.out.println("Please enter a whole number");
				sc.nextLine();
				continue;
			}
			bet = sc.nextInt();
			sc.nextLine();
			
			//verify if bet > balance
			if(bet > balance) {
				System.out.println("Insufficient amount");
				continue;
			}
			//verify if bet>0
			else if(bet <= 0) {
				System.out.println("Bet must be greater than 0");
				continue;
			}
			//subtract bet from balance
			else {
				balance -= bet;
			}
			
			//spin row
			System.out.println("Spinning...");
			row = spinRow();
			
			//print row
			printRow(row);
			
			//get pay out
			payout = getPayOut(row, bet);
			if(payout > 0) {
				System.out.println("You won $"+payout);
				balance += payout;
			}
			else {
				System.out.println("Sorry you lost this round...");
			}
			
			//play again?
			if (balance > 0) {
			    System.out.print("Want to play again? (yes/no): ");
			    choice = sc.nextLine().trim();
			}
			
		}
		
		System.out.println("Game Over!...");
		System.out.println("Your Final Balance is: $"+ balance);
	}
	
	static String[] spinRow() {
		String[] symbols = {"🤍", "🍒", "🍉", "🍋", "🔔"};
		String[] row = new String[3];
		Random  rng = new Random();
		
		for(int i =0; i<3; i++) {
			row[i] = symbols[rng.nextInt(symbols.length)];
		}
		return row;
	}
	
	static void printRow(String[] row) {
		System.out.println(" "+ String.join(" | ", row) );
	}
	
	static int getPayOut(String[] row, int bet) {
	    boolean left = row[0].equals(row[1]);
	    boolean right = row[1].equals(row[2]);

	    if (left && right) {
	        return bet * switch (row[1]) {
	            case "🍒" -> 5;
	            case "🍉" -> 8;
	            case "🍋" -> 10;
	            case "🔔" -> 15;
	            case "🤍" -> 25;
	            default -> 0;
	        };
	    }
	    if (left || right) {
	        return bet * switch (row[1]) {
	            case "🍒", "🍉", "🍋" -> 1;  // bet returned
	            case "🔔", "🤍" -> 2;
	            default -> 0;
	        };
	    }
	    return 0;
	}
}
