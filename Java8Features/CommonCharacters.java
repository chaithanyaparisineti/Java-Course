package Java8Features;

import java.util.List;
import java.util.stream.Collectors;

public class CommonCharacters {

	public static void main(String[] args) {
		String str="hello";
		String str1="world";
		 List<Character> result = str.chars()
	                .mapToObj(c -> (char)c)
	                .filter(c -> str1.indexOf(c) != -1)
	                .distinct()
	                .collect(Collectors.toList());

	        System.out.println(result);
	    }
	}