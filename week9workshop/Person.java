package week9workshop;

class Person {
    int id;
    String name;
    double basicSalary;
    static String collegeName = "ABC College";

    public Person(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    public double calculateAnnualSalary() {
        return basicSalary * 12;
    }
}

class Teacher extends Person {
    private String subject;
    private double bonus;

    public Teacher(int id, String name, double basicSalary, String subject, double bonus) {
        super(id, name, basicSalary);
        this.subject = subject;
        this.bonus = bonus;
    }

    @Override
    public double calculateAnnualSalary() {
        return super.calculateAnnualSalary() + bonus;
    }
}

class Staff extends Person {
    private int workingHours;
    private double ratePerHour;

    public Staff(int id, String name, double basicSalary, int workingHours, double ratePerHour) {
        super(id, name, basicSalary);
        this.workingHours = workingHours;
        this.ratePerHour = ratePerHour;
    }

    public double calculateSalary() {
        return workingHours * ratePerHour;
    }
}

