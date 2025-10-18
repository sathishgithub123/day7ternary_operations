package day7ternaryoperator;

import java.util.Scanner;

public class Bank_account_status {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        /*Write a Java program to check the account balance and classify it:
         "Good Standing" if the balance is greater than or equal to $1000
          "Low Balance" if the balance is between $500 and $999
           "Account Overdrawn" if the balance is less than $500*/
		Scanner scanner = new Scanner(System.in);

        System.out.print("Enter account balance: $");
		double balance= scanner.nextDouble();
		
		String status = (balance >= 1000) ? "Good Standing" :
            (balance >= 500) ? "Low Balance" :
            "Account Overdrawn";


		System.out.println("Account Balance: $" + balance);
		System.out.println("Account Status: " + status);

		scanner.close();	
		
		
	}

}
