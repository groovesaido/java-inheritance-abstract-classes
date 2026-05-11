import java.util.Scanner;

abstract class Employee{
    protected String name,gender;
    protected int payrollNo,yob;
    protected double tax=0.3,gross,taxedAmount;
    static Scanner input= new Scanner(System.in);
    public void setdetails(){
        System.out.println("Enter Customer's name");
        name= input.nextLine();
        System.out.println("Enter payroll number for "+name);
        payrollNo= input.nextInt();
        System.out.println("Enter gender for "+name);
        gender= input.next();
        System.out.println("Enter year of birth for "+name);
        yob= input.nextInt();
    }
    public abstract void getgross();
    public void netsalary(){
        taxedAmount = gross*tax;
    }
    public void displaydetails(){
        System.out.println("Name: "+name+"\npayroll number: "+payrollNo+"\nGender: "+gender+
        "\nyear of birth: "+yob+"\ngross salary: "+gross+"\ntax rate: "+(tax*100)+"%\ntaxed amount: "+taxedAmount+
        "\nNet salary: "+(gross-taxedAmount));
    }
}

class Permanent extends Employee{
    protected int basic,allowance;
    @Override public void getgross() {
        System.out.println("Enter the basic salary for "+name);
        basic= input.nextInt();
        System.out.println("Enter the total allowances for "+name);
        allowance= input.nextInt();
        gross=basic+allowance;
    }
}
class Casual extends Employee{
    protected double rate;
    protected int days;
     @Override public void getgross() {
        System.out.println("Enter the rate of payment for "+name);
        rate= input.nextInt();
        System.out.println("Enter the number of days worked by "+name);
        days= input.nextInt();
        gross=days*rate;
    }
}
public class EmployeeCreation {
    public Scanner input = new Scanner(System.in);
    public void main(String[] args){
        Permanent Pe= new Permanent();
        Casual Ca= new Casual();
        System.out.println("Is the Employee Casual or Permanent\n1.Casual\n2.Permanent");
        int choice= input.nextInt();
        switch (choice) {
            case 1:
                System.out.println("Creating Casual Employee");
                Ca.setdetails();
                Ca.getgross();
                Ca.netsalary();
                Ca.displaydetails();
                break;
            case 2:
                System.out.println("Creating Permanent Employee");
                Pe.setdetails();
                Pe.getgross();
                Pe.netsalary();
                Pe.displaydetails();
                break;
        
            default:
                System.out.println("Invalid Entry");
                break;
        }    
}}
