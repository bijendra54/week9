package week9workshop;

public class CollegeApp {
    public static void main(String[] args) {
        Teacher teacher = new Teacher(1, "Bijendra", 50000, "Computer Science", 5000);
        System.out.println("Teacher Annual Salary: " + teacher.calculateAnnualSalary());

        Staff staff = new Staff(2, "Ram", 40000, 160, 200);
        System.out.println("Staff Salary: " + staff.calculateSalary());

        System.out.println("College Name: " + Person.collegeName);
    }
}

