package Chapter03.whileTest;

import java.util.Scanner;

public class WhileTest04 {

	public static void main(String[] args) {
		Scanner s= new Scanner(System.in);
		
		while(true) {
			System.out.print("자바 점수: ");
			int sc = s.nextInt();
			
			if(sc<0 || sc>100) System.out.println("0~100까지의 점수만 입력해주십시오");
			else {
				if(sc>=60) {System.out.println("합격"); break;}
				else System.out.println("불합격");break;
			}
			
		}
		System.out.println("시마이");
	}

}
