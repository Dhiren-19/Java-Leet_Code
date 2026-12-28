package TempCon;
import java.util.Scanner;

public class TempConv {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		//TempConvsn using ternary operator
		//variable = (condition) ? ifTrue:ifFalse ;
		
		double temp;
		double newtemp;
		String unit;
		
		System.out.println("Enter the temperature: ");
		temp = sc.nextDouble();
		
		System.out.println("Convert to Celsius (C) or Farenheit (f)? : ");
		unit = sc.next();
		
		newtemp = (unit.equalsIgnoreCase("C")) ? (temp-32)*5/9 : (temp*5/9)+32;
	
		System.out.printf("%.2f%s", newtemp, unit);
	}

}
