package week9workshop;


public class payroll
{
     public static void main(String[] args) {
        permanentEmployee e1 = new permanentEmployee(1, "Alice", 30000, 5000, 4000);
       
        e1.displayemployee();
        System.out.println("Bonus: " + e1.CalculateBonus());
        System.out.println("Total Salary: " + e1.calculateTotalSalary());

        System.out.println();

        contractemployee e2 = new contractemployee(2, "Bob", 1000, 20);
        
        e2.displayemployee();
        System.out.println("Bonus: " + e2.CalculateBonus());
        System.out.println("Total Salary: " + e2.calculateTotalSalary());
    }


}