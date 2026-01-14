package chapter02;

public class LogicTest_11 {

	public static void main(String[] args) {
		int num1 = 10;
		int num2 = 20;
		
		System.out.println("---AND---");
		boolean flag1 = (num1 > 10) && (num2 > 20);
		System.out.println("false && false : " + flag1);
		
		boolean flag2 = (num1 > 10) && (num2 > 0);
		System.out.println("false && true : " + flag2);
		
		boolean flag3 = (num1 > 0) && (num2 > 20);
		System.out.println("true && false : " + flag3);
		
		boolean flag4 = (num1 > 0) && (num2 > 0);
		System.out.println("true && true : " + flag4);
		
		
		
		System.out.println("---OR---");
		flag1 = (num1 > 10) || (num2 > 20);
		System.out.println("false || false : " + flag1);
		
		flag2 = (num1 > 10) || (num2 > 0);
		System.out.println("false || true : " + flag2);
		
		flag3 = (num1 > 0) || (num2 > 20);
		System.out.println("true || false : " + flag3);
		
		flag4 = (num1 > 0) || (num2 > 0);
		System.out.println("true || true : " + flag4);

		
		// num1과 num2가 같음, 혹은 같지 않음
		flag1 = (num1 == num2);
		System.out.println(flag1);
		
		flag2 = (num1 != num2);
		System.out.println(flag2);
		
		
	}

}
