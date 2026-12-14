package Java8Features;

import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstRepeatingCharacter {

    public static void main(String[] args) {

        String str = "swiss";

        Character result = str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() > 1)
                .map(entry -> entry.getKey())
                .findFirst()
                .orElse(null);

        System.out.println(result);
    }
}
