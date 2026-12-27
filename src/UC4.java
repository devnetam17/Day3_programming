
import java.util.Random;

public class UC4 {
    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        int WAGE_PER_HOUR = 20;
        int FULL_TIME = 1;
        int PART_TIME = 2;
        int FULL_DAY_HOURS = 8;
        int PART_TIME_HOURS = 8;

        Random random = new Random();

        int attendance = random.nextInt(3);

        switch (attendance) {

            case 1:
                int fullTimeWage = WAGE_PER_HOUR * FULL_DAY_HOURS;
                System.out.println("Employee is Full Time");
                System.out.println("Daily Wage: " + fullTimeWage);
                break;

            case 2:
                int partTimeWage = WAGE_PER_HOUR * PART_TIME_HOURS;
                System.out.println("Employee is Part Time");
                System.out.println("Daily Wage: " + partTimeWage);
                break;

            default:
                System.out.println("Employee is Absent");
                System.out.println("Daily Wage: 0");
        }
    }
}
