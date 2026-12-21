public class PatternProgrames {
    public static void main(String[] args) {

        // Square
        for (int i = 1; i <= 4; i++) {
        for (int j = 1; j <= 4; j++) {
        System.out.print(" * ");
        }
        System.out.println();
        }

        // Right Triangle

        for (int i = 1; i <= 4; i++) {
        for (int j = 1; j <= i; j++) {
        System.out.print(" * ");
        }
        System.out.println();
        }

        // Inverted Triangle
        for (int i = 1; i <= 4; i++) {
        for (int j = 4; j >= i; j--) {
        System.out.print(" * ");

        }
        System.out.println();
        }

        // Pyrimad
        for (int i = 1; i <= 5; i++) {
            for (int j = 5; j >= i; j--) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(" * ");
            }
            System.out.println();
        }

        // Number
        for (int i = 0; i <= 4; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i);
            }
            System.out.println();
        }
    }

}
