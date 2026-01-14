package Chapter03.whileTest;

import java.util.Scanner;

public class WhileTest09 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int ans=7, input;
		
		do {
			System.out.print("1~10 숫자: ");
			input = s.nextInt();
			
			if(input>ans) System.out.println("DOWN");
			else if(input<ans) System.out.println("UP");
		}while(input != ans);
		
		System.out.println("GOOD");

	}

}
