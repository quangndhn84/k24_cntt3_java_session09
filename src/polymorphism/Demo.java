package polymorphism;

public class Demo {
    public static void main(String[] args) {
        OverloadingDemo old = new OverloadingDemo();
        old.addNumbers(5,7);
        old.addNumbers(7.3F, 2.5F);
    }
}
