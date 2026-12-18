package Java8Features;

import java.util.Optional;

//optional helps handle situations where a value might be absent and reduces the need for direct null checks.
public class optionalClass {
	public static void main(String[] args) {
		String name="java";
		Optional<String>op=Optional.ofNullable(name);
		System.out.println(op.orElse("Default values"));
		

	}

}
