package chapter02;

import java.util.Scanner;

public class Condition_15 {

	public static void main(String[] args) {
		// 삼항 연산
		
		int a = 20;
		int b = 15;
		boolean result;
		
		result = a >= b ? true : false;
		System.out.println(result);
		
		int n1 = 10;
		int n2 = 20;
		char result2;
		
		result2 = (++n1 == n2) ? 'Y' : 'N';
		System.out.println(result2);
		
		Scanner s = new Scanner(System.in);
		System.out.print("나이를 입력 : ");
		int old = s.nextInt();
		
		String result3;
		result3 = old>=19 ? "성인" : "미성년";
		System.out.println(result3);
		
		int father = 38;
		int mother = 45;
		String ch=(father > mother) ? "연상" : "연하";
		System.out.println(ch);
	}

}
