// Base class with common properties and methods
class Employee {
    protected String name;
    protected int id;
    protected double baseSalary;

    public Employee(String name, int id, double baseSalary) {
        this.name = name;
        this.id = id;
        this.baseSalary = baseSalary;
    }

    public double calculateSalary() {
        return baseSalary;
    }

    public void displayDetails() {
        System.out.println("ID: " + id + " | Name: " + name + " | Role: " + getClass().getSimpleName());
        System.out.println("Total Salary: ₹" + calculateSalary());
    }
}

// Child class 1: Developer
class Developer extends Employee {
    private String programmingLanguage;
    private double projectBonus;

    public Developer(String name, int id, double baseSalary, String programmingLanguage, double projectBonus) {
        super(name, id, baseSalary);
        this.programmingLanguage = programmingLanguage;
        this.projectBonus = projectBonus;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + projectBonus;
    }

    public void writeCode() {
        System.out.println(name + " is writing code in " + programmingLanguage + ".");
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Primary Stack: " + programmingLanguage);
        writeCode();
        System.out.println("----------------------------------------");
    }
}

// Child class 2: Manager
class Manager extends Employee {
    private int teamSize;
    private double managementAllowance;

    public Manager(String name, int id, double baseSalary, int teamSize, double managementAllowance) {
        super(name, id, baseSalary);
        this.teamSize = teamSize;
        this.managementAllowance = managementAllowance;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + managementAllowance;
    }

    public void conductReview() {
        System.out.println(name + " is conducting performance reviews for a team of " + teamSize + " members.");
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Team Size: " + teamSize);
        conductReview();
        System.out.println("----------------------------------------");
    }
}

// Child class 3: Intern
class Intern extends Employee {
    private int durationMonths;

    public Intern(String name, int id, double stipend, int durationMonths) {
        super(name, id, stipend);
        this.durationMonths = durationMonths;
    }

    public void attendTraining() {
        System.out.println(name + " is attending training sessions during a " + durationMonths + "-month internship.");
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Internship Duration: " + durationMonths + " months");
        attendTraining();
        System.out.println("----------------------------------------");
    }
}

// Main class to test the hierarchy
public class Main {
    public static void main(String[] args) {
        Employee dev = new Developer("Aarav Sharma", 101, 65000, "Java", 10000);
        Employee mgr = new Manager("Priya Nair", 102, 90000, 8, 20000);
        Employee intern = new Intern("Rohan Verma", 103, 15000, 6);

        dev.displayDetails();
        mgr.displayDetails();
        intern.displayDetails();
    }
}