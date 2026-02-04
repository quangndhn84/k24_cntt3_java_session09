package inheritance;

import java.util.Scanner;

public class Person {
    //1. Properties | Fields | Attributes
    private String name;
    private int age;
    private String address;
    private boolean sex;

    //2. Constructors: hàm tạo
    public Person() {
    }

    public Person(String name, int age, String address, boolean sex) {
        this.name = name;
        this.age = age;
        this.address = address;
        this.sex = sex;
    }

    //3. Methods: hành vi của đối tượng trong thế giới thực
    //3.1. Getter/Setter: truy cập vào các thuộc tính
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public boolean isSex() {
        return sex;
    }

    public void setSex(boolean sex) {
        this.sex = sex;
    }

    //3.2. Method Behavior: các phương thức thể hiện hành vi của đối tượng
    public void inputData(Scanner scanner) {
        System.out.println("Nhập vào tên của bạn:");
        this.name = scanner.nextLine();
        System.out.println("Nhập vào tuổi của bạn:");
        this.age = Integer.parseInt(scanner.nextLine());
        System.out.println("Nhập vào địa chỉ của bạn:");
        this.address = scanner.nextLine();
        System.out.println("Nhập vào giới tính của bạn:");
        this.sex = Boolean.parseBoolean(scanner.nextLine());
    }

    public void displayData() {
        System.out.printf("Tên: %s - Tuổi: %d - Địa chỉ: %s - Giới tính: %s\n",
                this.name, this.age, this.address, this.sex ? "Nam" : "Nữ");
    }
}
