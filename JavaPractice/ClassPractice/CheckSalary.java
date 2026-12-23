package JavaPractice.ClassPractice;

class Employee {
    int salary;
    String name;

    public void checkSalary(Employee e) {
        if (this.salary > e.salary) {
            System.out.println(this.name + " has higher salary");
        } else if (this.salary < e.salary) {
            System.out.println(e.name + " has higher salary");
        } else {
            System.out.println("Both have same salary");
        }
    }

}

public class CheckSalary {
    public static void main(String[] args) {
        Employee rahul = new Employee();
        Employee rohan = new Employee();

        rahul.name = "Rahul";
        rahul.salary = 30000;

        rohan.name = "Rohan";
        rohan.salary = 40000;

        rahul.checkSalary(rohan);

    }
}
