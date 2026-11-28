public class Employee {
    public static void main(String[] args) {
        Employ e1 = new Employ(1,"Vikas", 5000);
        Employ e2 = new Employ(2,"ABC",4000);

        e2.displaydetails();


    }
}

class Employ{
    int empId;
    String name;
    int salary;

    Employ(int empId, String name, int salary){
        this.empId= empId;
        this.name = name;
        this.salary=salary;
    }

    void displaydetails(){
        System.out.println("Emp ID: "+ empId);
        System.out.println("Emp Name: "+ name);
        System.out.println("Salary: "+ salary);

    }
}