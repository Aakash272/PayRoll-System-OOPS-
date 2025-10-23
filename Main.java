import java.util.ArrayList;

abstract class Employee{
    private String name;
    private int id;
    public Employee(String name,int id){
        this.name=name;
        this.id=id;
    }

    public String getName(){
        return name;
    }
    public int getId(){
        return id;
    }
    abstract public double calculateSalary();
 @Override
public String toString() {
    return "Employee [name=" + name + ", id=" + id + ", salary=" + calculateSalary() + "]";
}

}

class Fulltime extends Employee{
    private double sal;
    public Fulltime(String name,int id, double sal){
        super(name, id);
        this.sal=sal;
    }
    public double calculateSalary(){
        return sal;
    }
}
class PartTime extends Employee{
    private double hrsal;
    private double hrrate;
    public PartTime(String name,int id,double hrsal,double hrrate){
        super(name, id) ;
        this.hrsal=hrsal;
        this.hrrate=hrrate;
    }
    public double calculateSalary(){
        return hrsal*hrrate;
    }
}
class PayRoll{
    private ArrayList<Employee> ap;
    public PayRoll(){
        ap=new ArrayList<>();
    }
    public void addEmployee(Employee emplo){
        ap.add(emplo);
    }
    public void removeEmployee(int id){
        Employee x=null;
       for(Employee emp:ap){
        if(emp.getId()==id){
            x=emp;
            break;
        }
       }
       if(x!=null){
        ap.remove(x);
       }
    }

    public void displyEmployee(){
        for(Employee x:ap){
            System.out.println(x);
        }
    }
}


class Main{
    public static void main(String[] args) {
        PayRoll p=new PayRoll();
        Fulltime emp1=new Fulltime("Aakash", 1, 50000);
        Fulltime emp2=new Fulltime("Rahul", 2, 40000);
   p.addEmployee(emp1);
   p.addEmployee(emp2);
   System.out.println("Initial Employee detail");
   p.displyEmployee();
   System.out.println("Remove Employee");
   p.removeEmployee(2);
System.out.println("Update Employee Detail");
p.displyEmployee();
    }
}