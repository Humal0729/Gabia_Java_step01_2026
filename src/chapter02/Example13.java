package chapter02;

import java.util.Scanner;

public class Example13 {

	public static void main(String[] args) {
		/*
		 * 1. Scanner를 이용하여 나이와 인원수를 입력받으세요.
		 * 2. 기본 입장료는 1인당 20,000원입니다.
		 * 3. 나이에 따른 할인율을 적용하세요.
		 *    - 7세 미만: 무료 (0원)
		 *    - 13세 미만: 50% 할인
		 *    - 65세 이상: 30% 할인
		 *    - 그 외: 정상가
		 * 4. 총 입장료를 계산하세요.
		 * 5. 5명 이상이면 단체 할인 10%를 추가로 적용하세요.
		 * 6. 삼항연산자를 활용하여 할인 적용 여부를 출력하세요.
		 */
		
		Scanner s = new Scanner(System.in);
		int baceprice = 20000;
		
		System.out.print("연령 : ");
		int age = s.nextInt();
		System.out.print("인원 : ");
		int people = s.nextInt();
		
		double price = age<7 ? 0 : age<13 ? baceprice*0.5 : 
			   age>65 ? baceprice*0.7 : baceprice;
		double total = price * people;
		total = people>=5 ? price*0.9*people : total*people;
		
		System.out.println(age + "세 " + people + "명의 총 입장료는: " + (int)total + "원 입니다.");
	}

}
