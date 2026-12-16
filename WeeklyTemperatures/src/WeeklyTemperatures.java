
/*
START
  Create ArrayList days with Monday through Sunday
  Create ArrayList temps with 7 average temperatures
  Set keepGoing to true
  WHILE keepGoing is true
      Ask user to enter a day, "week", or "exit"
      Read input
      IF input is "exit"
          Set keepGoing to false
          Display goodbye message
      ELSE IF input is "week"
          Set total to 0
          FOR each index from 0 to 6
              Display day and temperature
              Add temperature to total
          END FOR
          Calculate average = total / 7
          Display weekly average
      ELSE
          Set found to false
          FOR each index from 0 to 6
              IF input matches the day at this index
                  Display day and temperature
                  Set found to true
              END IF
          END FOR
          IF found is false
              Display "Invalid entry" message
          END IF
      END IF
  END WHILE
END
*/
import java.util.ArrayList;
import java.util.Scanner;

public class WeeklyTemperatures {
public static void main(String[]args) {
	Scanner input = new Scanner(System.in);

	//ArrayList to store the days of the week
	ArrayList<String> days = new ArrayList<>();
	days.add("Monday");
	days.add("Tuesday");
	days.add("Wednesday");
	days.add("Thursday");
	days.add("Friday");
	days.add("Saturday");
	days.add("Sunday");
	
	//ArrayList to store the average temperature for each day
	ArrayList<Double> temps = new ArrayList<>();
	temps.add(42.5);
	temps.add(45.0);
	temps.add(39.8);
	temps.add(48.2);
	temps.add(51.0);
	temps.add(47.6);
	temps.add(44.3);
	
	boolean KeepGoing = true;
	
	//Keep asking until the user types "exit"
	while (KeepGoing) {
		System.out.print("\nEnter a day of the week (Monday-Sunday), \"week\", or \"exit\": ");
		String choice = input.nextLine().trim();
		
		if (choice.equalsIgnoreCase("exit")) {
			KeepGoing = false;
			System.out.println("Goodbye!");
			
		} else if (choice.equalsIgnoreCase("week")) {
			double total = 0;
			System.out.println("\nTemperatures for the week:");
			
			//Loop through every day and add up the temperatures
			for (int i = 0; i < days.size(); i++) {
				System.out.println(days.get(i) + ": " + temps.get(i) + " F");
				total = total + temps.get(i);
			}
			
			double average = total / temps.size();
			System.out.printf("Weekly average: %.1f f%n", average);
			
		} else {
			boolean found = false;
			
			//Look for the day the user typed
			for (int i = 0; i < days.size(); i++) {
				if (choice.equalsIgnoreCase(days.get(i))) {
				System.out.println(days.get(i) + ": " +  temps.get(i) + " F");
				found = true;
			}
		}
		
		if (!found) {
			System.out.println("Invalid entry. Please type a day like \"Monday\", or \"week\".");
		}
	}
	
} // end of while loop

	input.close();
    } // end of main
} // end of class