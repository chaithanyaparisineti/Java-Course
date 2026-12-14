package Java8Features;
interface Vehicle{
	default void start() {
		System.out.println("Vehicle Started");
	}
}
public class DefaultMethods implements Vehicle{
	public static void main(String[] args) {
		DefaultMethods obj=new DefaultMethods();
		obj.start();

	}

}
