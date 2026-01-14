package chapter02;

public class Example08 {

	public static void main(String[] args) {
		/*
		 * 1. 피자는 총 5판이 있고, 한 판당 8조각입니다.
		 * 2. 친구는 12명입니다.
		 * 3. 친구 한 명당 먹을 수 있는 피자 조각 수를 계산하세요.
		 * 4. 남는 피자 조각 수를 계산하세요.
		 * 5. 결과를 출력하세요.
		 */
		int pizza = 5;
		int piece = 8;
		int freind = 12;
		int total = pizza * piece;
		
		int per = total / freind;
		int remain = total % freind;
		
		System.out.println("인당 " + per + "조각을 먹고, " + remain + "조각이 남는다.");
	}

}
