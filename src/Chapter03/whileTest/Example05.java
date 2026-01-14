package Chapter03.whileTest;

import java.util.Scanner;

public class Example05 {

	public static void main(String[] args) {
		int cnt, num;
		boolean run = true;
		String bread = ""; 
		Scanner scan = new Scanner(System.in);
		
		while(run) {
			System.out.println("------------------------------------------");
			System.out.println("1. 빵 개수만 선택 | 2.빵 개수와 종류 선택 | 3.종료");
			System.out.println("------------------------------------------");
			System.out.print("선택>>");
			
			num=Integer.parseInt(scan.nextLine()); //1. 2. 3
			switch (num) {
			case 1: {
				System.out.print("빵 개수 입력: ");
				cnt=Integer.parseInt(scan.nextLine());
				if(cnt>0) {
					for(int i=1; i<=cnt; i++) {
						System.out.println("빵 " + i + "개");
					}
					System.out.println("빵 " + cnt + "개가 완성되었습니다.");
				}
				else System.out.println("빵은 1개 이상부터 만들 수 있습니다.");
				break;
			}
			case 2: {
				System.out.print("빵 개수 입력: ");
				cnt=Integer.parseInt(scan.nextLine());
				if(cnt>0) {
					System.out.print("빵 종류 입력: ");
					bread=scan.nextLine();
					for(int i=1; i<=cnt; i++) {
						System.out.println(bread + "빵 " + i + "개");
					}
					System.out.println(bread + "빵 " + cnt + "개가 완성되었습니다.");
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
