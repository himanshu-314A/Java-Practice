import java.util.Scanner;

public class Calculater {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number1 : ");
        double num1 = sc.nextDouble();
        System.out.print("Enter a Number2 : ");
        double num2 = sc.nextDouble();
        System.out.print("Enter a Operator to perform a calculation (+, -, *, /, %): ");
        char operator = sc.next().charAt(0);

        switch (operator) {
            case '+':
                System.out.println(num1 + num2);
                break;
            case '-':
                System.out.println(num1 - num2);
                break;
            case '*':
                System.out.println(num1 * num2);
                break;
            case '/':
                System.out.println(num1 / num2);
                break;
            case '%':
                System.out.println(num1 % num2);
                break;
        
            default:
                System.out.println("Enter a valid input");
                break;
        }

        sc.close();
    }
}
