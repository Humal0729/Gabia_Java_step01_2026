package chapter02;

import java.util.Scanner;

public class Example06 {

	public static void main(String[] args) {
		// 한 자릿수 숫자를 입력받아 (scan)
		// 숫자가 짝수인지 홀수인지 출력하는 프로그램(삼항 연산자 사용)
		
		Scanner s = new Scanner(System.in);
		System.out.print("한 자리수 숫자를 입력: ");
		int a = s.nextInt();
		String result = a%2==1 ? "홀수" : "짝수";
		System.out.println(result);
	}

}
