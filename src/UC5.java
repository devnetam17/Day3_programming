
import java.util.Random;

public class UC5 {
    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        int WAGE_PER_HOUR = 20;
        int FULL_TIME = 1;
        int PART_TIME = 2;
        int FULL_DAY_HOURS = 8;
        int PART_TIME_HOURS = 8;
        int WORKING_DAYS = 20;

        int totalWage = 0;

        Random random = new Random();

        for (int day = 1; day <= WORKING_DAYS; day++) {

            int attendance = random.nextInt(3);
            int dailyWage = 0;

            if (attendance == FULL_TIME) {
                dailyWage = WAGE_PER_HOUR * FULL_DAY_HOURS;
            } else if (attendance == PART_TIME) {
                dailyWage = WAGE_PER_HOUR * PART_TIME_HOURS;
            } else {
                dailyWage = 0;
            }

            totalWage = totalWage + dailyWage;

            System.out.println("Day " + day + " Wage: " + dailyWage);
        }

        System.out.println("Total Monthly Wage: " + totalWage);
    }
}
