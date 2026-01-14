package Chapter03.forTest;

import java.util.Scanner;

public class For03 {

	public static void main(String[] args) {
		int i, sum=0;
		Scanner s = new Scanner(System.in);
		
		System.out.print("숫자를 입력: ");
		int num = s.nextInt();
		
		for(i=0; i<=num; i++) {
			sum += i;
			System.out.println(i + "  " +sum);
		}
	}

}
