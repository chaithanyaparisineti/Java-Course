package Java8Features;
import java.util.*;

public class Main {
    public static void main(String[] args) {

        List<String> names = Arrays.asList(
            "Apple", "Amazon", "Java", "Angular", "Spring"
        );

        long count = names.stream()
                          .filter(s -> s.startsWith("A"))
                          .count();

        System.out.println(count);
    }
}