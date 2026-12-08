package Java8Features;
//java 8 allows
interface demo {

    static void display() {
        System.out.println("Static method called");
    }
}
public class interfaceStaticmethods {

    public static void main(String[] args) {
        demo.display();
    }
}
