package Chapter03.switchTest;

import java.util.Scanner;

public class Example02 {

	public static void main(String[] args) {
		/*
		 * 사용자로부터 요일을 입력받아(1~7) 해당 요일에 어떤 음식을 먹을지 출력하는 프로그램을 작성하세요. 
		 * (월요일:떡볶이,화요일:스파게티,------,일요일:초밥)-->여러분이 먹고싶은거 아무거나
		 */
		String day, food="";
		Scanner s = new Scanner(System.in);
		
		System.out.print("오늘은 무슨요일?(예:금요일) ");
		day = s.nextLine();
		
		switch (day) {
		case "월요일": food = "돈까스"; break;
		case "화요일": food = "국밥"; break;
		case "수요일": food = "치킨"; break;
		case "목요일": food = "피자"; break;
		case "금요일": food = "파스타"; break;
		case "토요일": food = "짬뽕"; break;
		case "일요일": food = "스테이크"; break;
		default: System.out.println(day + "은 없는 요일");
		}
		if (food.equals("")) System.out.println("다시 입력해주세요");
		else System.out.println(day + "은 " + food + " 먹는 날");
	}

}
