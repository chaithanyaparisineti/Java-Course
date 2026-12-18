package Java8Features;
interface Mul{
	int num(int a, int b);
}
public class LambdaMul {
	public static void main(String[] args) {
		Mul obj=(a,b) -> a*b;
		System.out.println("Total:"+obj.num(10, 20));

	}

}
