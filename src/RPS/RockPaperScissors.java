package RPS;
import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Random rng = new Random();
		
		String[] choices = {"Rock", "Scissors", "Paper"};
		String playerChoice;
		String computerChoice;
		String playAgain = "Yes";
		
		do {
			//GET CHOICE FROM THE USER
			System.out.print("Enter your move (Rock, Paper, Scissors): ");
			playerChoice = sc.nextLine();
			
			if(!playerChoice.equalsIgnoreCase("Rock") &&
					!playerChoice.equalsIgnoreCase("Paper") && 
					!playerChoice.equalsIgnoreCase("Scissors"))
					{
							System.out.println("Invalid Choice"); }
			
			//GET RANDOM CHOICE FROM THE COMPUTER
			computerChoice = choices[rng.nextInt(3)];
			System.out.println("Computer Choice: "+ computerChoice);
			
			//CHECK WIN CONDITION
			if(playerChoice.equalsIgnoreCase(computerChoice)) {
				// Tie
				System.out.println("It's a tie!");
			}
			
			else if((playerChoice.equalsIgnoreCase("Rock") && computerChoice.equalsIgnoreCase("Scissors")) ||
					(playerChoice.equalsIgnoreCase("Scissors") && computerChoice.equalsIgnoreCase("Paper")) ||
					(playerChoice.equalsIgnoreCase("Paper") && computerChoice.equalsIgnoreCase("Rock"))){
				// You win
				System.out.println("You won!");
			}
			
			else {
				// You loose
				System.out.println("You loose!");
			}
			//ASK TO PLAY AGAIN
			
			System.out.print("Play again? (yes/no): ");
			playAgain = sc.nextLine();
			
		} while(playAgain.equalsIgnoreCase("yes"));
		
		//END MESSAGE
		System.out.println("Thankyou for playing!");
		
		
		sc.close();

	}

}
