package JavaPractice.ClassPractice;
class Employee{
int id;
int salary ;
int marks ; 
String name;
public void getdetails(){
    System.out.println("My id is :" + id);
    System.out.println("My Nmae is :" + name);
    System.out.println("My salary is :"+salary);  
}
public int getmarks(){
    return marks;
}
public int getSalary(){
    return salary;
}

}

public class EmployeeClass {
    public static void main(String[] args) {
        
        Employee pagal = new Employee();
        Employee kind = new Employee();
        Employee Rahul = new Employee();
        Employee Mohan = new Employee();
        pagal.id = 34;
        pagal.name = "rahul"; 
        pagal.salary = 34;
        pagal.marks = 78;

        kind.id = 56;
        kind.name = "prince";
        kind.salary = 78 ;
        kind.marks = 90;

        Rahul.salary = 30000;
        Mohan.salary = 40000;

        pagal.getdetails();
        kind.getdetails();
        int marks = pagal.getmarks();
        System.out.println(marks);
       System.out.println(Rahul.getSalary());
       System.out.println(Mohan.getSalary());
        
    }
}
