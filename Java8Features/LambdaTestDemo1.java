package Java8Features;
interface Demo{
	void show();
}
public class LambdaTestDemo1 {
	public static void main(String[] args) {
		Demo d=()->{			//Syntax:- (parameters) -> expression
			System.out.println("Hello Java");
		};
		d.show();
	}

}
