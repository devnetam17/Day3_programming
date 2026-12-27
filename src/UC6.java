
import java.util.Random;

public class UC6 {
    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        int WAGE_PER_HOUR = 20;
        int FULL_TIME = 1;
        int PART_TIME = 2;
        int FULL_DAY_HOURS = 8;
        int PART_TIME_HOURS = 8;

        int MAX_WORKING_DAYS = 20;
        int MAX_WORKING_HOURS = 100;

        int totalWorkingDays = 0;
        int totalWorkingHours = 0;
        int totalWage = 0;

        Random random = new Random();

        while (totalWorkingHours < MAX_WORKING_HOURS &&
                totalWorkingDays < MAX_WORKING_DAYS) {

            totalWorkingDays++;

            int attendance = random.nextInt(3);
            int workingHours = 0;

            if (attendance == FULL_TIME) {
                workingHours = FULL_DAY_HOURS;
            } else if (attendance == PART_TIME) {
                workingHours = PART_TIME_HOURS;
            } else {
                workingHours = 0;
            }

            int dailyWage = workingHours * WAGE_PER_HOUR;

            totalWorkingHours = totalWorkingHours + workingHours;
            totalWage = totalWage + dailyWage;

            System.out.println("Day: " + totalWorkingDays);
            System.out.println("Working Hours: " + workingHours);
            System.out.println("Daily Wage: " + dailyWage);
        }

        System.out.println("Total Working Days: " + totalWorkingDays);
        System.out.println("Total Working Hours: " + totalWorkingHours);
        System.out.println("Total Monthly Wage: " + totalWage);
    }
}
