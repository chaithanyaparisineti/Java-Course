package Java8Features;

import java.util.ArrayList;
import java.util.List;

public class StreamSumOfElements {

	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		int sum=list.stream()
				.mapToInt(Integer::intValue)
				.sum();
		System.out.println("sum:"+ sum);

	}

}
