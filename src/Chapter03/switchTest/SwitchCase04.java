package Chapter03.switchTest;

import java.util.Scanner;

public class SwitchCase04 {

	public static void main(String[] args) {
		char lank;
		Scanner s = new Scanner(System.in);
		
		System.out.print("회원의 등급은 어떻게 되나요? ");
		lank = s.nextLine().charAt(0);
		// A, a -> 최우수고객
		// B, b -> 우수고객
		// 나머지 -> 일반고객
		
		switch (lank) {
		case 'A', 'a': System.out.println("최우수 고객"); break;
		case 'B', 'b': System.out.println("우수 고객"); break;
		default: System.out.println("일반 고객");
		}
	}
}
