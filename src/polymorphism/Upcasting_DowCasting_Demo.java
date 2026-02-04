package polymorphism;

public class Upcasting_DowCasting_Demo {
    public static void main(String[] args) {
        ChildClass chid = new ChildClass();
        //Upcasting --> Ngầm định
        SuperClass parent = chid;
        SuperClass superObject = new SuperClass();
        //DownCasting --> Tường minh
        ChildClass childObject = (ChildClass) superObject;
    }
}
