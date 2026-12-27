
import java.util.Random;

public class UC2 {
    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        int IS_FULL_TIME = 1;
        int WAGE_PER_HOUR = 20;
        int FULL_DAY_HOURS = 8;

        Random random = new Random();

        int attendance = random.nextInt(2);

        if (attendance == IS_FULL_TIME) {
            int dailyWage = WAGE_PER_HOUR * FULL_DAY_HOURS;

            System.out.println("Employee is Present");
            System.out.println("Daily Employee Wage: " + dailyWage);
        } else {
            System.out.println("Employee is Absent");
            System.out.println("Daily Employee Wage: 0");
        }
    }
}
