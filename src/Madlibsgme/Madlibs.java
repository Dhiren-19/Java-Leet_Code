package Madlibsgme;

import java.util.Scanner;

public class Madlibs {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		String adjective1;
		String noun1;
		String adjective2;
		String verb1;
		String adjective3;
		
		System.out.print("Enter an adjective: ");
         adjective1 = scanner.nextLine();
        System.out.print("Enter another adjective: ");
         adjective2 = scanner.nextLine();
        System.out.print("Enter one more adjective: ");
         adjective3 = scanner.nextLine();
        System.out.print("Enter a noun: ");
         noun1 = scanner.nextLine();
        System.out.print("Enter a verb (e.g. dance): ");
         verb1 = scanner.nextLine();
        
		System.out.println("\nOne " + adjective1 + " evening, Wolverine kicked off his boots, grabbed a controller and decided to try Marvel Rivals.");
	    System.out.println("\"How hard can it be, bub?\" he grumbled. He picked himself as his hero, of course.");
	    System.out.println("The match began, and his team charged into a " + adjective2 + " battlefield.");
	    System.out.println("Suddenly, an enemy jumped out holding a giant " + noun1 + ".");
	    System.out.println("Wolverine popped his claws, nearly slicing the controller in half, and began to " + verb1 + " like never before.");
	    System.out.println("His teammates cheered as he won the final fight.");
	    System.out.println("\"That,\" he said with a grin, \"was the most " + adjective3 + " blast I've had in years!\"");
	
	    scanner.close();
	}

}
