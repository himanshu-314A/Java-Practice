package JavaPractice.ClassPractice;

class employee {
    int salary;
    String name;

    public int getsalary() {
        return salary;
    }

    public String getsname() {
        return name;
    }

    public void setname(String n) {
        name = n;

    }
}

class cellphone {
    public void ring() {
        System.out.println("Ringing");
    }

    public void vibrate() {
        System.out.println("vibreating");
    }

    public void callfrinend() {
        System.out.println("rohan");
    }
}

class Square {

    int side;
    int area;
    int perimeter;

    public int side() {
        return side;
    }

    public int area() {
        area = side * side;
        return area;
    }

    public int perimeter() {
        perimeter = 4 * side;
        return perimeter;
    }
}

class Rectangle {
    int length;
    int breadth;
    int area;
    int perimeter;

   

    public int area() {
        area = length * breadth ;
        return area;

    }

    public int perimeter() {
        perimeter = 2*(length + breadth) ;
        return perimeter;

    }
}




public class harrayEmployee {
    public static void main(String[] args) {

        // problem 1
        employee pk = new employee();
        pk.salary = 10000;
        pk.setname("jonny");
        int Salary = pk.getsalary();
        System.out.println(Salary);
        System.out.println(pk.getsname());

        // problem 2

        cellphone asus = new cellphone();
        asus.ring();
        asus.vibrate();
        asus.callfrinend();

        // problem 3
        Square value = new Square();
        value.side = 3;
        System.out.println(value.side());
        System.out.println(value.area());
        System.out.println(value.perimeter());


        // problem 4 
        Rectangle value2 = new Rectangle();
        value2.length = 4;
        value2.breadth = 2;
        System.out.println(value2.area());
        System.out.println(value2.perimeter());

    }
}
