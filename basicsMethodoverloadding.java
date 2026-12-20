public class basicsMethodoverloadding {
    static void change(int a) {
        System.out.println(a);
    }

    static void change2(int arr[]) {
        arr[0] = 90;
    }

    static void foo() {
        System.out.println("Good Moarning Bro!");
    }

    static void foo(int a, int b) {  //Perameters
        System.out.println("Good Moarning " + a + " Bro!");
        System.out.println("Good Moarning " + b + " Bro!");
    }

    public static void main(String[] args) {
        change(34);
        int marks[] = { 56, 78, 98, 76, 54 };
        change2(marks);
        System.out.println(marks[0]);

        // Method Overloading
        foo();
        foo(30, 70);//Argumrnts
    }
}