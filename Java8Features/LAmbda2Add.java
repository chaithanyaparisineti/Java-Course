package Java8Features;
interface Add{
	int sum(int a,int b);
}
public class LAmbda2Add {
	public static void main(String[] args) {
		Add obj=(a,b) -> a+b;
		System.out.println("Total:"+obj.sum(10, 20));
	}

}
