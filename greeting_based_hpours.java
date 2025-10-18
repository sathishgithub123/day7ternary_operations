package day7ternaryoperator;

import java.util.Scanner;

public class greeting_based_hpours {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*"Good Morning" if the hour is between 5 AM and 12 PM
		"Good Afternoon" if the hour is between 12 PM and 5 PM
		"Good Evening" if the hour is between 5 PM and 10 PM
		"Good Night" if the hour is between 10 PM and 5 AM*/
		Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the hour (0-23): ");
        int hour = scanner.nextInt();

        String valid = (hour < 0 || hour > 23) ? "Invalid hour. Please enter 0-23." : "";

        
        String greeting = (hour >= 5 && hour < 12) ? "Good Morning" :
                          (hour >= 12 && hour < 17) ? "Good Afternoon" :
                          (hour >= 17 && hour < 22) ? "Good Evening" :
                          "Good Night";

        int hour12 = (hour == 0 || hour == 12) ? 12 : hour % 12;
        String period = (hour < 12) ? "AM" : "PM";

        
        System.out.println((valid != "") ? valid :
            "Greeting: " + greeting + "\nTime:" + hour12 + " " + period);

        scanner.close();
    }
}

