package Java8Features;
@java.lang.FunctionalInterface
interface calculator{
	int add(int a,int b);
}
public class FunctionalInterface {
	public static void main(String[] args) {
		calculator obj=(a,b)->a+b;
		System.out.println("Total:"+obj.add(10, 20));
	}
}
