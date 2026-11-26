import java.util.Arrays;
import java.util.Scanner;

public class basicArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
        System.out.println(Arrays.toString(arr));
        int sumofarr = 0;
        for (int i = 0; i < arr.length; i++) {
        System.out.println(arr[i]);
        sumofarr = sumofarr + arr[i];
        }

        // Sum of array
        System.out.println(sumofarr);

        // average of array
        System.out.println("average og arr is =" + (sumofarr / arr.length));

        // find largest num in array
        int arr1[] = { 10, 30, 50, 40, 90, 60 };
        int largest = arr1[0];
        for (int i = 0; i < arr1.length; i++) {
        if (arr1[i] > largest) {
        largest = arr1[i];
        }
        }
        System.out.println(" largest array is = " + largest);

        // find smallest number in array
        int arr2[] = { 10, 30, 50, 40, 90, 60 };
        int smallest = arr2[4];
        for (int i = 0; i < arr2.length; i++) {
        if (arr2[i] < smallest) {
        smallest = arr2[i];
        }
        }
        System.out.println(" smallest array is = " + smallest);

        // Count Odd or Even number
        int arr3[] = new int[10];
        int evencount = 0;
        int oddcount = 0;
        System.out.print(" Enter a array :");

        for (int i = 0; i < arr3.length; i++) {
        arr3[i] = sc.nextInt();
        if (arr3[i] % 2 ==0) {
        evencount++;
        }else {
        oddcount++;
        }

        }
        System.out.println(evencount);
        System.out.println(oddcount);

        // print array in reverse order
        int arr4[] = new int[10];
        System.out.print("Enter an array : ");
        for (int i = 0; i < arr4.length; i++) {
        arr4[i] = sc.nextInt();
        }

        for (int i = arr4.length -1; i >=0; i--) {
        System.out.println(arr4[i]);
        }

        // Search a number in a array
        int arr5[] = new int[10];
        System.out.print("Enter an array : ");
        for (int i = 0; i < arr5.length; i++) {
          arr5[i] = sc.nextInt();
        }

        sc.close();
    }
}
