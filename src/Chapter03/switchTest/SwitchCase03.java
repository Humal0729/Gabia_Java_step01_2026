package Chapter03.switchTest;

import java.util.Scanner;

public class SwitchCase03 {

	public static void main(String[] args) {
		int month, day=0;
		Scanner s = new Scanner(System.in);
		
		System.out.print("월을 입력(1~12): ");
		month = s.nextInt();
		
		switch (month) {
		case 1,3,5,7,8,10,12: day = 31; break;
		case 4,6,9,11: day = 30; break;
		case 2: day = 28; break;
		default: System.out.println(month + "월은 없음");
		}
		if(day != 0) System.out.println(month + "월은 " + day + "일 까지");
	}

}
