import java.util.Random;
import java.util.Scanner;

public class NumberGuessing {
    public static void main(String[] args) {

        Random random = new Random();
        int computer = random.nextInt(100) + 1;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to Guess : ");
        int guess = sc.nextInt();
        int count = 1;
        while (computer != guess && count < 7) {
            if (computer > guess) {
                System.out.println("To Low");
            } else if (computer < guess) {
                System.out.println("To High ");
            }
            System.out.print("Guess Again : ");
            guess = sc.nextInt();

            count++;
        }
        if (computer == guess) {
            System.out.println("Correct Guess" + computer);
            System.out.println("Total count : " + count);
        } else {
            System.out.println("Game Over !");
            System.out.println("Correct Number : " + computer);
        }

        sc.close();
    }
}
