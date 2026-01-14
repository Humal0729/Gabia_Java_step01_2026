package chapter02;

import java.util.Scanner;

public class Example10 {

	public static void main(String[] args) {
		/*
		 * 1. Scanner를 이용하여 용돈 금액을 입력받으세요.
		 * 2. 용돈을 3명에게 똑같이 나눠줍니다.
		 * 3. 한 명당 받는 금액을 계산하세요.
		 * 4. 나머지 금액을 계산하세요.
		 * 5. 나머지 금액이 있으면 "나머지 ○원은 저금하세요!", 
		 *    없으면 "딱 떨어집니다!"를 출력하세요.
		 * 6. 삼항연산자를 사용하세요.
		 */
		Scanner s = new Scanner(System.in);
		System.out.print("용돈주세요: ");
		int money = s.nextInt();
		int per = money / 3;
		int remain = money % 3;
		System.out.print("한 사람당 " + per + "원을 받고, ");
        System.out.println((remain!=0) ? ("나머지 " + remain + "원은 저금하세요!") : "딱 떨어집니다!");
	}

}
