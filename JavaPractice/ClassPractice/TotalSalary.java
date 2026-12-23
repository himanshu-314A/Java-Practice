package JavaPractice.ClassPractice;

class Employee {
    int salary;
    String name;

    public int getSalary() {
        return salary;
    }


}

public class TotalSalary {
    public static void main(String[] args) {
        Employee employee1 = new Employee();
        Employee employee2 = new Employee();
      

        employee1.salary = 25000;
        employee2.salary = 35000;

        
        System.out.println(" Total Salary is : " + (employee1.getSalary() + employee2.getSalary()));

    }
}
