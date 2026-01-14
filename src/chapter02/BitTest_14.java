package chapter02;

import java.util.Scanner;

public class BitTest_14 {

	public static void main(String[] args) {
		// 키보드 입력 받기
		
		Scanner S1 = new Scanner(System.in);
		System.out.print("1번 숫자 입력: ");
		int num1 = S1.nextInt();
		
		System.out.print("2번 숫자 입력: ");
		int num2 = S1.nextInt();
		
		int andResult = num1 & num2;
		int orResult = num1 | num2;
		int xorResult = num1 ^ num2;
		System.out.println("Bit AND 결과 : " + andResult);
		System.out.println("Bit OR 결과 : " + orResult);
		System.out.println("Bit XOR 결과 : " + xorResult);
		
	}

}
