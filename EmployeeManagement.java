import java.util.*;

public class EmployeeManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Employee> empList = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== Employee Menu =====");
            System.out.println("1. Add Temporary Employee");
            System.out.println("2. Add Permanent Employee");
            System.out.println("3. Calculate Salary");
            System.out.println("4. Display All Employees");
            System.out.println("5. Search Employee by ID");
            System.out.println("6. Update Employee Details");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int tid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String tname = sc.nextLine();
                    System.out.print("Enter Hours Worked: ");
                    int hours = sc.nextInt();
                    System.out.print("Enter Rate per Hour: ");
                    double rate = sc.nextDouble();

                    empList.add(new TemporaryEmployee(tid, tname, hours, rate));
                    break;

                case 2:
                    System.out.print("Enter ID: ");
                    int pid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String pname = sc.nextLine();
                    System.out.print("Enter Basic Salary: ");
                    double basic = sc.nextDouble();
                    System.out.print("Enter Bonus: ");
                    double bonus = sc.nextDouble();

                    empList.add(new PermanentEmployee(pid, pname, basic, bonus));
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    int sid = sc.nextInt();

                    for (Employee e : empList) {
                        if (e.getEmpId() == sid) {
                            System.out.println("Salary: " + e.calculateSalary()); 
                        }
                    }
                    break;

                case 4:
                    for (Employee e : empList) {
                        e.displayDetails();
                        System.out.println("-------------------");
                    }
                    break;

                case 5:
                    System.out.print("Enter Employee ID to search: ");
                    int searchId = sc.nextInt();

                    for (Employee e : empList) {
                        if (e.getEmpId() == searchId) {
                            e.displayDetails();
                        }
                    }
                    break;

                case 6:
                    System.out.print("Enter Employee ID to update: ");
                    int uid = sc.nextInt();

                    for (Employee e : empList) {
                        if (e.getEmpId() == uid) {

                            if (e instanceof TemporaryEmployee) {
                                System.out.print("Enter new Hours: ");
                                int h = sc.nextInt();
                                System.out.print("Enter new Rate: ");
                                double r = sc.nextDouble();

                                ((TemporaryEmployee) e).updateDetails(h, r);

                            } else if (e instanceof PermanentEmployee) {
                                System.out.print("Enter new Basic Salary: ");
                                double b = sc.nextDouble();
                                System.out.print("Enter new Bonus: ");
                                double bo = sc.nextDouble();

                                ((PermanentEmployee) e).updateDetails(b, bo);
                            }

                            System.out.println("Updated successfully!");
                        }
                    }
                    break;

                case 7:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}