package Java8Features;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
public class SecondHighestlowest {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5, 7, 3, 8, 2);
        int secondHighest = numbers.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .get();
        int secondLowest = numbers.stream()
                .distinct()
                .sorted()
                .skip(1)
                .findFirst()
                .get();

        System.out.println("Second Highest: " + secondHighest);
        System.out.println("Second Lowest: " + secondLowest);
    }
}
