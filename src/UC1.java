
import java.util.Random;

public class UC1 {
    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        int IS_FULL_TIME = 1;

        Random random = new Random();

        int attendance = random.nextInt(2);

        if (attendance == IS_FULL_TIME) {
            System.out.println("Employee is Present");
        } else {
            System.out.println("Employee is Absent");
        }
    }
}
