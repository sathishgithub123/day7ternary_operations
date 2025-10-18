package day7ternaryoperator;

import java.util.Scanner;

public class discount_calculation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*20% discount if the total amount is greater than or equal to 1000
		10% discount if the total amount is between 500 and 999
		No discount if the amount is less than 500*/
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter total amount: ");
		double totalAmount= scanner.nextDouble();
		
		double discount = (totalAmount >= 1000) ? 0.20 :
            (totalAmount >= 500) ? 0.10 : 
            0.0;
		
		double discountamount=totalAmount*discount;
		double finalamount = totalAmount - discount;

        System.out.println("Total Amount: " + totalAmount);
        System.out.println("Discount Rate: " + (discount * 100) + "%");
        System.out.println("Discount Amount: " + discountamount);
        System.out.println("Final Amount to Pay: " + finalamount);
		
		
	}

}
