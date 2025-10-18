package day7ternaryoperator;

import java.util.Scanner;

public class categorize_person_into_age {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		
		System.out.println("enter the age group:");
		int age = scanner.nextInt();
		

        String ageGroup = (age < 12) ? "Child" :
                          (age <= 19) ? "Teenager" :
                          (age <= 64) ? "Adult" :
                          "Senior";

        System.out.println("Age: " + age);
        System.out.println("Age Group: " + ageGroup);
	}

}
