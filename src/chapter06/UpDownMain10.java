package chapter06;

import java.util.Scanner;

public class UpDownMain10 {

	public static void main(String[] args) {
		int select;
		String check = "계속";

		// 객체생성
		UpDown updown = new UpDown();
		Scanner s = new Scanner(System.in);
		
		while(check == "계속") {
			System.out.print("숫자 입력(1~50): ");
			select = Integer.parseInt(s.nextLine());
			check = updown.UpDownTest(select);
		}

	}

}
