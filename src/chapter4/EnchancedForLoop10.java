package chapter4;

public class EnchancedForLoop10 {

	public static void main(String[] args) {
		int numbers[] = { 10, 20, 30, 40, 50 };
		
		for(int num1: numbers) {
			System.out.print(num1+" ");
		}
		
		System.out.println();
		
		int num[] = { 5, 10, 15, 20, 25 };
		int sum = 0;
		
		for(int i: num) {
			System.out.print(i + " ");
			sum+=i;
		}
		System.out.println();
		System.out.println("합: " + sum);

	}

}
