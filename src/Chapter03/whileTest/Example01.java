package Chapter03.whileTest;

import java.util.Scanner;

public class Example01 {

	public static void main(String[] args) {
		/* 사용자가 "no"를 입력하기 전까지 
		계속해서 메시지를 입력받고, 출력하는 프로그램을 만들어보세요.
		(do-while사용)*/
		
		String input, message="";
		Scanner s = new Scanner(System.in);
		
		System.out.println("메시지 입력(종료는 no 입력)");
		do {
			System.out.print("> ");
			input = s.nextLine();
			message += input;
			System.out.println();
		}while(!input.equals("no"));
		System.out.println(message);

	}

}
