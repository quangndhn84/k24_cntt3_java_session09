package inheritance;

import java.util.Scanner;

public class Student extends Person{
    //1. Properties | Fields | Attributes
    private String studentId;
    private float avgGrade;

    public Student() {
    }

    public Student(String name, int age, String address, boolean sex, String studentId, float avgGrade) {
        super(name, age, address, sex);
        this.studentId = studentId;
        this.avgGrade = avgGrade;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public float getAvgGrade() {
        return avgGrade;
    }

    public void setAvgGrade(float avgGrade) {
        this.avgGrade = avgGrade;
    }

    public void inputDataStudent(Scanner scanner) {
        super.inputData(scanner);
        System.out.println("Nhập vào mã sinh viên:");
        this.studentId = scanner.nextLine();
        System.out.println("Nhập vào điểm trung bình:");
        this.avgGrade = Float.parseFloat(scanner.nextLine());
    }

    public void displayDataStudent() {
        super.displayData();
        System.out.printf("Mã SV: %s - Điểm TB: %.1f\n",
                this.studentId, this.avgGrade);
    }
}
