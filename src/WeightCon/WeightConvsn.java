package WeightCon;
import java.util.Scanner;

public class WeightConvsn {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		double kg;
		double lbs;
		double result;
		int op;
		System.out.println("Weight COnversion Program");
		
		System.out.println("1. Convert lbs > kgs");
		System.out.println("2. Convert kgs > lbs");
		System.out.println("Enter the option: ");
		op = sc.nextInt();
		
		if(op == 1) {
			System.out.println("Enter the weight in lbs: ");
			lbs = sc.nextDouble();
			kg = lbs*0.45359237;
			System.out.printf("The weight after conversion is: %.2f", kg);
		}
		
		else if(op==2) {
			System.out.println("Enter the weight in kgs: ");
			kg = sc.nextDouble();
			lbs = kg/0.45359237;
			System.out.printf("The weight after conversion is: %.2f", lbs);
		}
		
		else {
			System.out.println("Retry");
		}
		
		sc.close();
		
	}

}
