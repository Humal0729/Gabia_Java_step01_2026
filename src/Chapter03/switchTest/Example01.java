package Chapter03.switchTest;

import java.util.Scanner;

public class Example01 {

	public static void main(String[] args) {
		/*사용자로부터 월을 입력받아, 해당 월의 계절을 출력하는 프로그램을 작성하세요.
		 * 봄:3-5월, 여름:6-8월, 가을:9-11월, 겨울: 12-2월*/
		Scanner s = new Scanner(System.in);
		
		System.out.println("월을 입력: ");
		int month = s.nextInt();
		String season = "";
		
		switch (month) {
		case 3,4,5: season = "봄"; System.out.println(month + "월의 계절은: " + season); break;
		case 6,7,8: season = "여름"; System.out.println(month + "월의 계절은: " + season); break;
		case 9,10,11: season = "가을"; System.out.println(month + "월의 계절은: " + season); break;
		case 12,1,2: season = "겨울"; System.out.println(month + "월의 계절은: " + season); break;
		default: System.out.println(month + "월은 없습니다.");;
		}
		
		
	}

}
