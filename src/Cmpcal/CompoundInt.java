package Cmpcal;
import java.util.Scanner;

public class CompoundInt {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		double principle;
		double rate;
		int timescompounded;
		int years;
		double finamount;
		char currency = '$';
		
		System.out.println("Enter the principle amount: ");
		principle = scanner.nextDouble();
		
		System.out.println("Enter the interest rate(in %): ");
		rate = scanner.nextDouble()/100;
		
		System.out.println("Enter the # times compounded per year: ");
		timescompounded = scanner.nextInt();
		
		System.out.println("Enter the # of year: ");
		years = scanner.nextInt();
		
		double rn = rate / timescompounded;
		int nt = timescompounded * years;
		
		finamount = principle * Math.pow((1+rn), nt);
		
		System.out.printf("The amount after %d year/s is %c%.2f", years, currency, finamount);
		
		scanner.close();
	}

}
