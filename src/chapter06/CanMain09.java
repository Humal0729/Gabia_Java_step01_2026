package chapter06;

import java.util.Scanner;

public class CanMain09 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int money = 0;
		
		Vending ven = new Vending();
		ven.init();
		
		System.out.println("돈을 넣으십시오");
		money = Integer.parseInt(s.nextLine());
		ven.showCans(money);
		
		System.out.println("음료를 선택하십시오");
		ven.outCan(s.nextLine());
		

	}

}
