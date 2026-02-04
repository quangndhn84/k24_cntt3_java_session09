package polymorphism;
public class OverridingDemo {
    public static void main(String[] args) {
        ChildClass child = new ChildClass();
        child.talk();
        //Declare type: compile-time
        //--> Khởi tạo đối tượng của lớp SuperClass
        //--> các phương thức của superClass
        SuperClass superObject = new ChildClass();
        superObject.talk();
        //Actual type: Runtime
        ChildClass childObject = new ChildClass();
        //--> Đối tượng childObject của lớp ChildClass
        childObject.talk();
        childObject.test();

        System.out.println("Đối tượng childObject là instace của lớp: "+ (childObject instanceof ChildClass));

    }
}
