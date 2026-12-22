package ExceptionHandling;

import java.io.*;

class Parent {
    void display() throws IOException {
        System.out.println("Parent method");
    }
}
class Child extends Parent {
    @Override
    void display() throws FileNotFoundException {
        System.out.println("Child method");
    }
}

public class OverrideException {
    public static void main(String[] args) throws IOException {
        Parent obj = new Child();
        obj.display();
    }
}
