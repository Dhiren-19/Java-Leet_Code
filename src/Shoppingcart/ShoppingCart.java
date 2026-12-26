package Shoppingcart;
import java.util.Scanner;

public class ShoppingCart {

	public static void main(String[] args) {
		int quantity;
		double price;
		char currency = '$';
		String item;
		double total;
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("What item would you like to buy? : ");
		item = scanner.next();
		
		System.out.println("What is the price of the item? : ");
		price = scanner.nextDouble();
		
		System.out.println("How many quantity?: ");
		quantity = scanner.nextInt();
		
		total = price * quantity;
		
		System.out.println("\nYou have bought "+ quantity+ " "+item+"/s");
		System.out.println("Your total is: "+currency+""+total);
		
		scanner.close();
		
	}

}
