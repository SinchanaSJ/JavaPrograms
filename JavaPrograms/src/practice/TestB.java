package practice;

public class TestB extends TestA{
	public static void main(String[] args) {
		System.out.println("Class B");
		TestA a= new TestA();
		a.main(args);
	}
}
