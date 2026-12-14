public class basicsMethods {
    // Two numbers ka sum print karo.
    // void jab koi value return nahi karta
    static void add(int x, int y) {
        System.out.println(x + y);
    }

    // Return jab method koi value vapass karta ha
    static int add1(int x, int y) {
        return x + y;
    }

    // Hello World print karne wala method banao.
    static void greet() {
        System.out.println("Hello world");
    }

    // Number even ya odd check karo.
    static void check(int a) {
        if (a % 2 == 0) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }
    }

    // Number ka square return karo.
    static void square(int b) {
        System.out.println(b * b);
    }

    // Three numbers mein maximum return karo.
    static void max(int a, int b, int c) {
        int max = a;
        if (b > max) {
            max = b;
        }
        if (c > max) {
            max = c;
        }

        System.out.println("Max number is : " + max);

    }

    // Factorial calculate karo.
    static void factorial(int a) {
        int sum = 1;
        for (int i = a; i > 0; i--) {
            sum = sum * i;
        }
        System.out.println(" factorial :" + sum);
    }

    // Two numbers multiply karke return karo.
    static int multiply(int a, int b) {
        int c = a * b;
        return c;
    }

    // Number ka table print karo.
    static void table(int a) {

        for (int i = 1; i <= 10; i++) {
           int  num = i*a;
            System.out.println(a + "x" + i + "=" + num);
        }

    }


    public static void main(String[] args) {
        add(10, 20);
        int a = add1(30, 30);
        System.out.println(a);
        greet();
        check(3);
        square(4);
        max(10, 40, 80);
        factorial(3);
        int mul = multiply(2, 3);
        System.out.println(mul);
        table(2);
    }

}
