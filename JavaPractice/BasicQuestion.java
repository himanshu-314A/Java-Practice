package JavaPractice;

import java.util.Scanner;

public class BasicQuestion {
    public static void main(String[] args) {
        // check weather a number is even or odd
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to check odd or even : ");
        int check = sc.nextInt();
        if (check % 2 == 0) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }
        sc.close();
    }
}
