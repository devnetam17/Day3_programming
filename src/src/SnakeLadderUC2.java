
import java.util.Random;

public class SnakeLadderUC2 {
    public static void main(String[] args) {

        int position = 0;

        Random random = new Random();

        int dice = random.nextInt(6) + 1;

        System.out.println("Welcome to Snake and Ladder Game");
        System.out.println("Player Position: " + position);
        System.out.println("Dice Number: " + dice);
    }
}
