package chapter02;

public class LogicTest_10 {

	public static void main(String[] args) {
		int num1 = 10;
		int i = 2;
		
		boolean val = ((i+=2) < 10 && (num1+=2) < 10);
		System.out.println(i);
		System.out.println(num1);
		System.out.println(val);
		System.out.println("------------------");
		
		val = ((i+=2) < 10 || (num1+=2) < 10);
		System.out.println(i);
		System.out.println(num1);
		System.out.println(val);
		System.out.println("------------------");
	}

}
