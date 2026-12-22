class Employee {
    int id;
    String name;
    int salary;

    public void printDetails() {
        System.out.println("my id is :" + id);
        System.out.println("my name is  :" + name);
    }

    public int getSalary(){
        return salary;
    }
}

public class javaclass {
    public static void main(String[] args) {
        System.out.println("Hello My name Is Himanshu");
        Employee Himanshu = new Employee();
        Employee Jonny = new Employee();

        Himanshu.id = 23;
        Himanshu.salary = 24;
        Himanshu.name = "himmo";

        Jonny.id = 45;
        Jonny.salary = 34;
        Jonny.name = "John";

        Himanshu.printDetails();
        Jonny.printDetails();
        int salary = Jonny.getSalary();
        System.out.println(salary);
    }
}
