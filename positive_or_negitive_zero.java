package day7ternaryoperator;

import java.util.Scanner;

public class positive_or_negitive_zero {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*Write a Java program to check if a given number is 
		 * positive, negative, or zero using a ternary operator.*/

		Scanner scanner = new Scanner(System.in);
		
		System.out.println(" enter the number:");
		int number = scanner.nextInt();
		
		String result =(number > 0) ? "Positive" :
            			(number < 0) ? "Negative" :
            						"Zero";
		System.out.println("The number is: " + result);
		scanner.close();

	}

}
