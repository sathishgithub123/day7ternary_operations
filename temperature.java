package day7ternaryoperator;

import java.util.Scanner;

public class temperature {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*If the temperature is above 30°C, print "Hot".
		If the temperature is between 15°C and 30°C, print "Moderate".
		Otherwise, print "Cold".*/
			
		Scanner scanner = new Scanner(System.in);
		
		System.out.println(" enter the temperature:");
		int temperature = scanner.nextInt();
		
		String result =(temperature >= 30) ? "HOT" :
						(temperature >15 && temperature<30) ? "moderate" :
											"cold";
		System.out.println("The temperature is: " + result);
		scanner.close();
  
	}

}
