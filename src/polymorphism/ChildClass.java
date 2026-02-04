package polymorphism;

public class ChildClass extends SuperClass{
    /*
    * Điều kiện để ghi đè:
    * - Cần:
    *   + Có quan hệ kế thừa
    * - Đủ:
    *   + Cùng kiểu dữ liệu trả về, tên phương thức, các tham số
    *   + Phạm vi truy cập (Access Modifier) của phương thức ghi đè phải lớn hơn hoặc bằng phương thức bị ghi đè
    * */
//    @Override
//    public void talk() {
//        System.out.println("Nói giọng miền Nam");
//    }
    public void test(){
        super.talk();
    }
}
