package week9workshop;


public class Employees
{
    int employeeid;
    String name;
    double basicSalary;
    
    Employees( int employeeid,String name,double basicSalary){
    this.employeeid=employeeid;
    this.name=name;
    this.basicSalary=basicSalary;
    }
    
    double CalculateBonus()
    {
        return basicSalary*0.10;
    }
    
    void displayemployee()
    {
        System.out.println("ID: " + employeeid);
        System.out.println("name: " + name);
        System.out.println("Basic salary: " + basicSalary);
    }
}

class permanentEmployee extends Employees
{
    double hra;// House Rent Allowance(HRA), Dearness Allowance(DA)
    double da;
    permanentEmployee(int employeeId, String name, double basicSalary, double hra, double da) {
        super(employeeId, name, basicSalary);
        this.hra = hra;
        this.da = da;
    }

    double calculateTotalSalary() {
        double bonus = super.CalculateBonus();
        return basicSalary + hra + da + bonus;
    }
}
class contractemployee extends Employees
{
    int workingDays;

    contractemployee(int employeeId, String name, double basicSalary, int workingDays) {
        super(employeeId, name, basicSalary);
        this.workingDays = workingDays;
    }

    double calculateTotalSalary() {
        return basicSalary * workingDays;
    }
}
