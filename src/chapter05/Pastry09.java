package chapter05;

import java.util.Scanner;

public class Pastry09 {

	//멤버변ㅅ
	
	//생성자 생략
	
	//메서드
	public void makeBread() {
		System.out.println("빵굽기");
	}
	
	//오버로딩
	public void makeBread(int cnt) {
		for(int i=0; i<cnt; i++) {
			System.out.println((i+1) + "번째 빵 굽기");
		}
		System.out.println(cnt + "개 빵 굽기 끝");
	}
	
	public void makeBread(int cnt, String name) {
		for(int i=0; i<cnt; i++) {
			System.out.println((i+1) + "번째 " + name + "빵 굽기");
		}
		System.out.println(cnt + "개 " + name+ "빵 굽기 끝");
	}
	//----------------------------------------------------------------
	
	void order() {
		boolean run=true;
		Scanner s = new Scanner(System.in);
		
		while(run) {
			System.out.println("------------------------------------------");
			System.out.println("1. 빵 개수만 선택 | 2.빵 개수와 종류 선택 | 3.종료");
			System.out.println("------------------------------------------");
			System.out.print("선택>>");
			
			int num=Integer.parseInt(s.nextLine()); //1. 2. 3
			switch (num) {
			case 1: {
				System.out.print("빵 개수 입력: ");
				int cnt1=Integer.parseInt(s.nextLine());
				if(cnt1>0) {
					makeBread(cnt1);
				}
				else System.out.println("빵은 1개 이상부터 만들 수 있습니다.");
				break;
			}
			case 2: {
				System.out.print("빵 개수 입력: ");
				int cnt1=Integer.parseInt(s.nextLine());
				if(cnt1>0) {
					System.out.print("빵 종류 입력: ");
					String bread=s.nextLine();
					makeBread(cnt1, bread);
				}
				else System.out.println("빵은 1개 이상부터 만들 수 있습니다.");
				break;
			}
			case 3: {
				System.out.println("시스템 종료");
				run = false;
				break;
			}
			default: System.out.println("1,2,3번 중 하나만 선택하십시오");
			}
			
		}
	}

}
