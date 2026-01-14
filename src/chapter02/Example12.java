package chapter02;

import java.util.Scanner;

public class Example12 {

	public static void main(String[] args) {
		/*
		 * 1. Scanner를 이용하여 100m 달리기 기록(초)을 입력받으세요.
		 * 2. 기록에 따라 등급을 판정하세요.
		 *    - 12초 미만: "올림픽 선수급!"
		 *    - 15초 미만: "운동선수급!"
		 *    - 15초 이상: "일반인 수준"
		 * 3. 입력받은 기록이 짝수인지 홀수인지도 판별하세요.
		 * 4. 두 개의 삼항연산자를 각각 사용하세요.
		 */
		
		Scanner s = new Scanner(System.in);
		System.out.print("달리기 기록: ");
		int rec = s.nextInt();
		
		String sm = rec % 2 == 0 ? "짝수" : "홀수";
		String sc = rec < 12 ? "올림픽 선수급!" : rec < 15 ? "운동선수급!" : "일반인 수준";
		
		System.out.println(sc);
		System.out.println(sm);
	}

}
