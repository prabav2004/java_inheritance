class PermanentEmployee extends Employee {
    private double basicSalary;
    private double bonus;

    public PermanentEmployee(int empId, String name, double basicSalary, double bonus) {
        super(empId, name);
        this.basicSalary = basicSalary;
        this.bonus = bonus;
    }

    @Override
    double calculateSalary() {
        return basicSalary + bonus;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Type: Permanent Employee");
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Salary: " + calculateSalary());
    }

    public void updateDetails(double basicSalary, double bonus) {
        this.basicSalary = basicSalary;
        this.bonus = bonus;
    }
}