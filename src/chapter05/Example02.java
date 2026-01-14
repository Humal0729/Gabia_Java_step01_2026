package chapter05;

public class Example02 {
	
	public int sum(int n1, int n2) {
		return n1+n2;
	}
	
	public static void total(int n1, int n2) {
		System.out.println("반환값: " + (n1+n2));
	}

	public static void main(String[] args) {
		Example02 Ex2 = new Example02();
		int num1=10;
		int num2=20;
		
		//반환값이 있는 메서드
		int result = Ex2.sum(num1, num2);
		System.out.print("반환값: " + result);
		System.out.println();
		
		//반환값이 없는 메서드
		total(num1, num2);

	}

}
