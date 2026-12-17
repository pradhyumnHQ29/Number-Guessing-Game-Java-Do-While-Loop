
import java.util.Scanner;

public class minigame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int myNum = (int) (Math.random() * 100) + 1;
        int userNumber;

        do {
            System.out.println("Guess my number (1-100): ");
            userNumber = sc.nextInt();

            if (userNumber == -1) {
                System.out.println("You quit the game!");
                break;
            }

            if (userNumber == myNum) {
                System.out.println("WOOOHOOO... CORRECT NUMBER!!");
                break;
            } else if (userNumber > myNum) {
                System.out.println("Your number is too large");
            } else {
                System.out.println("Your number is too small");
            }

        } while (userNumber >= 0);

        System.out.println("My number was: " + myNum);

        
    }
}
