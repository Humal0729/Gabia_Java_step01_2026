package chapter02;

import java.util.Scanner;

public class Example05 {

	public static void main(String[] args) {
		/*Scanner 을 사용하여 
		두 개의 불리언(boolean) 변수 isSunny와 isWarm을 입력받아, 
		날씨가 화창하면서 따뜻한지 여부를 출력하는 프로그램을 작성하세요.
		(날씨가 화창하면서 따뜻한지에 대한 변수 isNiceWeather 으로 작성하세요.)*/
		
		Scanner s = new Scanner(System.in);
		boolean isSunny, isWarm, isNiceWeather;
		
		System.out.print("날씨가 화창한가? (true / false)");
		String ans = s.next();
		isSunny = ans == "true" ? true : false;
		
		System.out.print("날씨가 따뜻한가? (true / false)");
		ans = s.next();
		isWarm = ans == "true" ? true : false;
		
		isNiceWeather = isSunny==true && isWarm==true ? true : false;
		System.out.println("isNiceWeather == " + isNiceWeather);
	}

}
