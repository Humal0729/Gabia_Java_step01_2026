package Chapter03.forTest;

import java.util.Scanner;

public class For05 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int i;
		
		System.out.println("0~11 숫자: ");
		int a = s.nextInt();
		
		if(a>0 && a<12) {
			for(i=1;i<=a;i++) {
				System.out.println("Merry Christmas");
			}
		} else {
			System.out.println("다시.");
		}
		System.out.println("시마이");
	}

}
