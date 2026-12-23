package JavaPractice.ClassPractice;

class Rectangle {
    int length;
    int breadth;
    int Area;

    public int getArea() {
        Area = length * breadth;
        return Area;
    }
}

public class areaofrectangle {
    public static void main(String[] args) {
        Rectangle Rectangle = new Rectangle();

        Rectangle.length = 10;
        Rectangle.breadth = 30;
        int Area = Rectangle.getArea();
        System.out.println(Area);
    }
}
