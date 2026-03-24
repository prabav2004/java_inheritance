class TemporaryEmployee extends Employee {
    private int hoursWorked;
    private double ratePerHour;

    public TemporaryEmployee(int empId, String name, int hoursWorked, double ratePerHour) {
        super(empId, name);
        this.hoursWorked = hoursWorked;
        this.ratePerHour = ratePerHour;
    }

    @Override
    double calculateSalary() {
        return hoursWorked * ratePerHour;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Type: Temporary Employee");
        System.out.println("Hours Worked: " + hoursWorked);
        System.out.println("Rate per Hour: " + ratePerHour);
        System.out.println("Salary: " + calculateSalary());
    }

    public void updateDetails(int hoursWorked, double ratePerHour) {
        this.hoursWorked = hoursWorked;
        this.ratePerHour = ratePerHour;
    }
}