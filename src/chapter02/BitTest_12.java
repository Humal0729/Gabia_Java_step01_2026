package chapter02;

public class BitTest_12 {

	public static void main(String[] args) {
		int num1 = 5;  // 0101
		int num2 = 10; // 1010
		
		// Bit 연산 => OR(|) : 하나라도 참이면 1;
		int result = num1|num2;
		System.out.println(result); // 1111이 되어 15
		
		// Bit 연산 => AND(&) : 둘다 참이면 1;
		result = num1&num2;
		System.out.println(result); // 0000이 되어 0
		
		// Bit 연산 => XOR(^) : 둘이 다르면 1;
		result = num1^num2;
		System.out.println(result); // 1111이 되어 15
		
		

	}

}
