package Java8Features;

public class CountVowels {
	public static void main(String[] args) {
		String str="programming";
		long count=str.chars().filter(c ->"aeiou".indexOf(c)!=-1)
				.count();
		System.out.println(count);
	}

}
