import java.util.Arrays;
import java.util.Scanner;

public class basicArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
        // System.out.println(Arrays.toString(arr));
        // int sumofarr = 0;
        // for (int i = 0; i < arr.length; i++) {
        // System.out.println(arr[i]);
        // sumofarr = sumofarr + arr[i];
        // }

        // // Sum of array

        // System.out.println(sumofarr);

        // // average of array

        // System.out.println("average og arr is =" + (sumofarr / arr.length));

        // // find largest num in array

        // int arr1[] = { 10, 30, 50, 40, 90, 60 };
        // int largest = arr1[0];
        // for (int i = 0; i < arr1.length; i++) {
        // if (arr1[i] > largest) {
        // largest = arr1[i];
        // }
        // }
        // System.out.println(" largest array is = " + largest);

        // // find smallest number in array

        // int arr2[] = { 10, 30, 50, 40, 90, 60 };
        // int smallest = arr2[4];
        // for (int i = 0; i < arr2.length; i++) {
        // if (arr2[i] < smallest) {
        // smallest = arr2[i];
        // }
        // }
        // System.out.println(" smallest array is = " + smallest);

        // // Count Odd or Even number

        // int arr3[] = new int[10];
        // int evencount = 0;
        // int oddcount = 0;
        // System.out.print(" Enter a array :");

        // for (int i = 0; i < arr3.length; i++) {
        // arr3[i] = sc.nextInt();
        // if (arr3[i] % 2 == 0) {
        // evencount++;
        // } else {
        // oddcount++;
        // }

        // }
        // System.out.println(evencount);
        // System.out.println(oddcount);

        // // print array in reverse order

        // int arr4[] = new int[10];
        // System.out.print("Enter an array : ");
        // for (int i = 0; i < arr4.length; i++) {
        // arr4[i] = sc.nextInt();
        // }

        // for (int i = arr4.length - 1; i >= 0; i--) {
        // System.out.println(arr4[i]);
        // }

        // // Search a number in a array

        // int arr5[] = new int[10];
        // System.out.print("Enter an array : ");
        // for (int i = 0; i < arr5.length; i++) {
        // arr5[i] = sc.nextInt();
        // }

        // // 2D Array

        // int arr6[][] = { { 1, 2, 3, 4, 5 }, { 6, 7, 8, 9, 10 } };
        // System.out.println(Arrays.deepToString(arr6));

        // // Create an array of 5 floats and calculate their sum

        // float arr7[] = { 25.0f, 20.6f, 10.8f, 45.8f, 65.4f };
        // float sum = 0;
        // for (int i = 0; i < arr7.length; i++) {
        // sum = sum + arr7[i];
        // }
        // System.out.println(sum);

        // // Write a programe to find out weather a given integer is present in an
        // given
        // // array or not

        // int arr8[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        // System.out.print("Enter a number to find array : ");
        // int findarr = sc.nextInt();
        // boolean found = false;

        // for (int i = 0; i < arr8.length; i++) {
        // if (findarr == arr8[i]) {
        // found = true;
        // }
        // }
        // if (found) {
        // System.out.print("present in this array");
        // } else {
        // System.out.print("not present");
        // }

        // // calculate the average markes from an array containing marks of
        // // all students in physics using for each loop

        // int phymarks[] = { 55, 65, 76, 35, 90, 95, 85, 87, 90, 45, 79, 40 };
        // int totalmarks = 0;

        // for (int i : phymarks) {
        // totalmarks = totalmarks + i;
        // }
        // double average = totalmarks / phymarks.length;
        // System.out.println("Average of all Students :" + average);

        // // Create a java programe to add two matrices of size 2x3

        // int matrice1[][] = { { 1, 2, 3 }, { 4, 5, 6 } };
        // int matrices2[][] = { { 1, 2, 3 }, { 4, 5, 6 } };

        // int sum1[][] = new int[2][3];

        // for (int i = 0; i < 2; i++) {
        // for (int j = 0; j < 3; j++) {
        // sum1[i][j] = matrice1[i][j] + matrices2[i][j];
        // }
        // }

        // for (int i = 0; i < 2; i++) {
        // for (int j = 0; j < 3; j++) {
        // System.out.print(sum1[i][j] + " ");
        // }
        // System.out.println();
        // }

        // // Write a Java Programe to reverce an array

        // System.out.print(" Enter an array :");
        // int reverce[] = new int[10];
        // for (int i = 0; i < reverce.length; i++) {
        // reverce[i] = sc.nextInt();
        // }
        // for (int i = reverce.length - 1; i >= 0; i--) {
        // System.out.print(reverce[i] + " ");
        // }

        // Write a java programe to find the maximum element in an array

        // System.out.print("Enter an array :");
        // int maxarr[] = new int[10];
        // for (int i = 0; i < maxarr.length; i++) {
        // maxarr[i] = sc.nextInt();

        // }
        // int max1 = maxarr[0];
        // for (int i = 0; i < maxarr.length; i++) {
        // if (maxarr[i] > max1) {
        // max1 = maxarr[i];
        // }
        // }
        // System.out.println(max1);

        // Write a java programe to find the minimum element in array

        // System.out.print("Enter an Array :");
        // int minarr[] = new int[10];
        // for (int i = 0; i < minarr.length; i++) {
        // minarr[i] = sc.nextInt();

        // }
        // int min1 = minarr[0];

        // for (int i = 0; i < minarr.length; i++) {
        // if (minarr[i] < min1) {
        // min1 = minarr[i];
        // }
        // }
        // System.out.println(min1);

        // Write a java programe to find weather an array is shorted or not
        System.out.print("Enter an Array :");
        int shorted[] = new int[10];
        for (int i = 0; i < shorted.length; i++) {
            shorted[i] = sc.nextInt();
        }

        Arrays.sort(shorted);
        System.out.println(Arrays.toString(shorted));
        sc.close();
    }
}
