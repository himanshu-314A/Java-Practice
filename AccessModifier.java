class MyEmployee {
    private int id;
    private String name;
    private int radius;
    private double area;
    private double perimeter;

    public void setid(int i) {
    id = i;
    }

    public int getid() {
    return id;
    }

    public void setname(String n) {
    name = n;
    }

    public String getname() {
    return name;
    }

    public void setradius(int r) {
        radius = r;
    }

    public double getarea() {
        area = 3.14 * (radius * radius);
        return area;
    }

    public double getperimeter() {
        perimeter = 2 * 3.14 * radius;
        return perimeter;
    }
}

public class AccessModifier {
    public static void main(String[] args) {

        MyEmployee himanshu = new MyEmployee();
        himanshu.setid(34);
        System.out.println(himanshu.getid());
        himanshu.setname("pagal");
        System.out.println(himanshu.getname());

        // Circle arae and perimeter
        himanshu.setradius(4);
        System.out.println("Area of circle : "+himanshu.getarea());
        System.out.println( "Perimeter of circle : "+himanshu.getperimeter());
    }
}
