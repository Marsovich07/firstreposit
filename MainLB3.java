import java.util.ArrayList;
class Employee {

    protected String name;
    protected int age;
    protected double baseSalary;
    public Employee(String name, int age,double baseSalary){
        this.name = name;
        this.age = age;
        this.baseSalary = baseSalary;
    }
    double calculateslary(){
        return baseSalary;
    }
    String getInfo(){
        return name+" "+age+" "+baseSalary;
    }
}
class Manager extends Employee{

    private double bonus;
    public Manager(String name, int age,double baseSalary, double bonus){
        super(name, age, baseSalary);
        this.bonus = bonus;
    }
    @Override
    double calculateslary(){
        return baseSalary + bonus;
    }
    @Override
    String getInfo(){
        return "manager " + name+" "+age+" "+baseSalary+" "+bonus;
    }
}
class Developer extends Employee {

    private int overtimeHours;
    private double fixSalary;
    public Developer(String name, int age, double baseSalary, int overtimeHours, double fixSalary) {
        super(name, age, baseSalary);
        this.fixSalary = fixSalary;
        this.overtimeHours = overtimeHours;
    }
    @Override
    double calculateslary(){
        return baseSalary + overtimeHours * fixSalary;
    }
    @Override
    String getInfo(){
        return "developer " + name+" "+age+" "+baseSalary+" "+overtimeHours;
    }
}
class Company {

    private ArrayList<Employee> employees = new ArrayList<Employee>();

    void addemployee(Employee e) {
        this.employees.add(e);
    }

    void printemployees() {
        for (int i = 0; i < employees.size(); i++) {
            String s = employees.get(i).getInfo();
            System.out.println(s);
        }
    }

    void sumsalary() {
        Double sum = 0.0;
        for (int i = 0; i < employees.size(); i++) {
            sum += employees.get(i).calculateslary();
        }
        System.out.println(sum);
    }

    void maxsalary() {
        double max = employees.get(0).calculateslary();
        for (Employee e : employees) {
            if (max < e.calculateslary()) {
                max = e.calculateslary();
            }
        }
        System.out.println(max);
    }
}
public class MainLB3{
    public static void main(String[] args){
        Manager Manager1 = new Manager("M1", 23, 1300,300);
        Developer Developer1 = new Developer("D1", 21, 1500,2,300);
        Manager Manager2 = new Manager("M2", 31, 1350,350);
        Developer Developer2 = new Developer("D2", 26, 1400,1,200);
        Manager Manager3 = new Manager("M3", 28, 1500,400);
        Company c1 = new Company();
        c1.addemployee(Manager1);
        c1.addemployee(Manager2);
        c1.addemployee(Manager3);
        c1.addemployee(Developer1);
        c1.addemployee(Developer2);
        c1.printemployees();
        c1.sumsalary();
        c1.maxsalary();
    }
}
