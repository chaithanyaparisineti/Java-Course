package Java8Features;
//Method References provide a shorter way to  call an Existing method using
import java.util.Arrays;
import java.util.List;

public class MethodReference {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Java", "Python", "React");
        names.forEach(System.out::println);
    }
}
