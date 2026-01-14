package chapter02;

import java.util.Scanner;

public class Example07 {

	public static void main(String[] args) {
		// 두 개의 숫자를 입력 받아서 첫 번째(num1) 숫자가 두 번째(num2) 숫자보다
		// 큰지 여부를 출력하는 프로그램을 작성하세요.
		
		Scanner s = new Scanner(System.in);
		
		System.out.print("1번 숫자: ");
		int num1 = s.nextInt();
		
		System.out.print("2번 숫자: ");
		int num2 = s.nextInt();
		
		String big = num1 > num2 ? "크다" : "작다";
		System.out.println("1번 숫자가 2번 숫자보다 " + big);

	}

}
