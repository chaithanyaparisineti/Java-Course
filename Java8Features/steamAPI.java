package Java8Features;
//stream API is used to process collections of data easily.
import java.util.Arrays;
import java.util.List;

public class steamAPI {

	public static void main(String[] args) {
		List<Integer>numbers=Arrays.asList(10,20,30,40,50);
		numbers.stream().filter(n->n>20).forEach(System.out::println);
	}

}
