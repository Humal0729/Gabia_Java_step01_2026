package Chapter03.whileTest;

import java.util.Scanner;

public class Example03 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int choice=0, balance=0, money=0;
		boolean run = true;
		
		while(run) {
			System.out.println("-------------------------------------");
			System.out.println("1.예금 | 2.출금 | 3.잔고 | 4.종료");
			System.out.println("-------------------------------------");
			System.out.print("선택> ");
			choice = Integer.parseInt(s.nextLine());
			switch (choice) {
			case 1: {
				System.out.print("예금액> ");
				money = Integer.parseInt(s.nextLine());
				if(money <= 0)System.out.println("0원 이하의 금액은 예금이 불가합니다.");
				else balance += money;
				break;
				}
			case 2: {
				System.out.print("출금액> ");
				money = Integer.parseInt(s.nextLine());
				if(money>balance) System.out.println("잔액보다 큰 금액은 인출이 불가합니다.");
				else if(money<0) System.out.println("0원보다 작은 금액은 인출이 불가합니다.");
				else balance -= money;
				break;
				}
			case 3: {
				System.out.print("잔고> " + balance + "\n");
				break;
				}
			case 4: {
				System.out.println("이용해주셔서 감사합니다.");
				run = false;
				break;
				}
			default: System.out.println("번호를 다시 선택해주십시오.");
			}
		}

	}

}
