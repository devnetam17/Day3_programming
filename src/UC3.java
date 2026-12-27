
import java.util.Random;

public class UC3 {
    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        int WAGE_PER_HOUR = 20;
        int FULL_TIME = 1;
        int PART_TIME = 2;
        int FULL_DAY_HOURS = 8;
        int PART_TIME_HOURS = 8;

        Random random = new Random();

        int attendance = random.nextInt(3);

        if (attendance == FULL_TIME) {
            int wage = WAGE_PER_HOUR * FULL_DAY_HOURS;
            System.out.println("Employee is Full Time");
            System.out.println("Daily Wage: " + wage);
        } else if (attendance == PART_TIME) {
            int wage = WAGE_PER_HOUR * PART_TIME_HOURS;
            System.out.println("Employee is Part Time");
            System.out.println("Daily Wage: " + wage);
        } else {
            System.out.println("Employee is Absent");
            System.out.println("Daily Wage: 0");
        }
    }
}
