package polymorphism;

public class OverloadingDemo {
    /*
     * Điều kiện nạp chồng:
     * - Cần:
     *       + Cùng trong 1 lớp
     *       + Cùng tên phương thức
     * - Đủ:
     *       + Khác số lượng tham số
     *       + Khác kiểu dữ liệu của tham số
     *       + Khác thứ tự tham số    *
     * */
    public int addNumbers(int firstNumber, int secondNumber) {
        return firstNumber + secondNumber;
    }

    public int addNumbers(int firstNumber, int secondNumber, int thirdNumber) {
        return firstNumber + secondNumber + thirdNumber;
    }

    public float addNumbers(float firstNumber, float secondNumber) {
        return firstNumber + secondNumber;
    }

    public void test(int number, String name) {

    }
    public void test(String name, int number) {

    }
}
