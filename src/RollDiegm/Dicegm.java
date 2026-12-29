package RollDiegm;
import java.util.Random;
import java.util.Scanner;

public class Dicegm {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Random rn = new Random();
		
		int numOfDie;
		int total = 0;
		
		System.out.println("EMter the # of dice to rool: ");
		numOfDie = sc.nextInt();
		
		if(numOfDie >0) {
			
			for(int i = 0; i< numOfDie; i++) {
				int roll = rn.nextInt(1, 7);
				System.out.println("You Rolled: "+ roll);
				printDie(roll);
				total += roll;
			}
			
			System.out.println("Total: "+ total);
		}
		else {
			System.out.println("# of dice must be greater than 0");
		}
	
		sc.close();
	}
	
	static void printDie(int r) {
		String die1 = """
				 +-------+     
				 |       |    
				 |   o   |    
				 |       |    
				 +-------+
				""";
		String die2 = """
				 +-------+     
				 | o     |    
				 |       |    
				 |     o |    
				 +-------+
				""";
		String die3 = """
				 +-------+     
				 | o     |    
				 |   o   |    
				 |     o |    
				 +-------+
				""";
		String die4 = """
				 +-------+     
				 | o   o |    
				 |       |    
				 | o   o |    
				 +-------+
				""";
		String die5 = """
				 +-------+     
				 | o   o |    
				 |   o   |    
				 | o   o |    
				 +-------+
				""";
		String die6 = """
				 +-------+     
				 | o   o |    
				 | o   o |    
				 | o   o |    
				 +-------+
				""";
		
		switch(r) {
			case 1:
				System.out.println(die1);
			break;
			case 2:
				System.out.println(die2);
			break;
			case 3:
				System.out.println(die3);
			break;
			case 4:
				System.out.println(die4);
			break;
			case 5:
				System.out.println(die5);
			break;
			case 6:
				System.out.println(die6);
			break;
			default:
				System.out.println(" ");
			break;
		}
	}

}
