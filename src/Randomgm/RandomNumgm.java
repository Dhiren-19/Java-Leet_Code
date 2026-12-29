package Randomgm;
import java.util.Scanner;
import java.util.Random;

public class RandomNumgm {

	public static void main(String[] args) {
		Random random = new Random();
		Scanner sc = new Scanner(System.in);
		
		int guess;
		int attempts = 0;
		int min = 1;
		int max = 100;
		int randomNumber = random.nextInt(min, max+1);
		
		System.out.println("Number guessing game");
		System.out.printf("Guess a number between %d and %d \n", min, max);
		
		do {
			System.out.println("Enter a guess: ");
			guess = sc.nextInt();
			attempts++;
			
			if(guess < randomNumber) {
				System.out.println("low!, try again...");
			}
			else if(guess > randomNumber) {
				System.out.println("High!, try again...");
			}
			else {
				System.out.println("Correct!, You have won.");
				System.out.println("Number of attempts: "+attempts);
			}
		}while(guess!=randomNumber);
	}

}
