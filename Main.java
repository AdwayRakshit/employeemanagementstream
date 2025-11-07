package com.example;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);

        EmployeeService service = new EmployeeServiceImpl();
        int choice;

        do {
            displayMenu();
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // clear newline

            try {
                switch (choice) {
                    case 1:
                        addEmployee(sc, service);
                        break;
                    case 2:
                        service.getAllEmployees().forEach(System.out::println);
                        break;
                    case 3:
                        System.out.println("Sort by: 1. Name  2. Salary");
                        int opt = sc.nextInt();
                        sc.nextLine();
                        if (opt == 1)
                            service.sortByName().forEach(System.out::println);
                        else if (opt == 2)

                            service.sortBySalaryDesc().forEach(System.out::println);
                        else
                            System.out.println("Invalid sort option");
                        break;
                    case 4:
                        System.out.print("Enter ID to search: ");
                        int id = sc.nextInt();
                        System.out.println(service.searchById(id));
                        break;
                    case 5:
                        System.out.print("Enter Department: ");
                        String dept = sc.nextLine();

                        service.filterByDepartment(dept).forEach(System.out::println);
                        break;
                    case 6:
                        System.out.printf("Average Salary: %.2f%n",
                                service.calculateAverageSalary());
                        break;
                    case 7:
                        System.out.println("Highest Paid: " +
                                service.getHighestPaidEmployee());
                        System.out.println("Lowest Paid: " +
                                service.getLowestPaidEmployee());
                        break;
                    case 8:
                        Map<String, List<Employee>> grouped =
                                service.groupByDepartment();
                        grouped.forEach((d, list) -> {
                            System.out.println("\nDepartment: " + d);
                            list.forEach(System.out::println);
                        });
                        break;
                    case 9:
                        System.out.println("Exiting... Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (EmployeeNotFoundException ex) {
                System.out.println("    " + ex.getMessage());
            } catch (Exception e) {
                System.out.println("  An error occurred: " + e.getMessage());
            }

        } while (choice != 9);
    }

    private static void displayMenu() {
        System.out.println("\n====== Employee Management Menu ======");
                System.out.println("1. Add Employee");
        System.out.println("2. Display All Employees");
        System.out.println("3. Sort Employees (Name / Salary)");
        System.out.println("4. Search Employee by ID");
        System.out.println("5. Filter Employees by Department");
        System.out.println("6. Calculate Average Salary");
        System.out.println("7. Find Highest & Lowest Paid Employee");
        System.out.println("8. Group Employees by Department");
        System.out.println("9. Exit");
        System.out.println("======================================");
    }
    private static void addEmployee(Scanner sc, EmployeeService service)
    {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Department: ");
        String dept = sc.nextLine();
        System.out.print("Enter Salary: ");
        double sal = sc.nextDouble();
        sc.nextLine();
        service.addEmployee(new Employee(id, name, dept, sal));
        System.out.println("Employee added successfully!");
    }




}


