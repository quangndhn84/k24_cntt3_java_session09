package practice;

import java.util.Scanner;

public class EmployeeManagement {
    public static Employee[] arrEmployees = new Employee[100];
    public static int currentIndex = 0;

    public static void addEmployee(Scanner scanner) {
        String empIdRegex = "E\\d{3}";
        arrEmployees[currentIndex] = new Employee();
        arrEmployees[currentIndex].inputData(scanner);
        currentIndex++;
    }
    public static void addManager(Scanner scanner) {
        arrEmployees[currentIndex] = new Manager();
        arrEmployees[currentIndex].inputManager(scanner);
        currentIndex++;
    }
}
