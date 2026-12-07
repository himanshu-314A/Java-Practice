import java.util.Scanner;

public class basicString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Print user input Name

        System.out.print("Enter Your name :");
        String name = sc.nextLine();
        System.out.println(name);

        // length of String

        System.out.print("Enter a place : ");
        String place = sc.next();
        System.out.println("Length : "+place.length());

        // Convert String into UpperCase And LowerCase
        System.out.println("UpperCase : "+place.toUpperCase());
        System.out.println("LowerCase : "+place.toLowerCase());

        // print first and last Charecter of a String
        System.out.println("First char " + place.charAt(0));
        System.out.println("First char " + place.charAt(place.length()-1));

        // Check Two String Are Equal or not
        System.out.print("Enter 1 word : ");
        String word1 = sc.next();
        System.out.print("Enter 2 word : ");
        String word2 = sc.next();

        System.out.println(" caseSensitive String : "+word1.equals(word2));
        System.out.println(" not CaseSensitive String: "+word1.equalsIgnoreCase(word2));

        // Reverse The String
        System.out.println("Enter a Word to reverse :");
        String word3 = sc.next() ;

        String reverseString = " " ;
        for (int i = word3.length()-1; i >= 0; i--) {
        reverseString = reverseString + word3.charAt(i) ;

        }

        // Write a java programe to replace space with underscore
        System.out.print("Enter a Word to replace :");
        String word4 = sc.nextLine();
        System.out.println(word4.replace(" ", "_"));

        // Write a java programe to detect double and triple space in a string
        System.out.print("Enter a Word :");
        String word5 = sc.nextLine();
        if (word5.contains("   ")) {
            System.out.println("Triple space is detected");
        } else if (word5.contains("  ")) {
            System.out.println("Double space is detected");
        } else {
            System.out.println("No space is detected");
        }

        sc.close();

    }
}
