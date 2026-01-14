package Chapter03.whileTest;

import java.util.Scanner;

public class Example06 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		boolean run = true;
		int choice, cnt, tmp, size, price,total=0;
		String menu, cof_counter="", des_counter="";
		
		while(run) {
			System.out.println("Smart Coffe Order System");
			System.out.println("1.커피 주문 | 2.디저트주문 | 3.영수증출력 | 4.종료");
			System.out.print("선택>> ");
			choice = Integer.parseInt(s.nextLine());
			
			switch (choice) {
			case 1: {
				price = 4000;
				menu="";
				System.out.print("주문 수량: ");
				cnt = Integer.parseInt(s.nextLine());
				System.out.print("온도 선택(1.핫 / 2.아이스): ");
				tmp = Integer.parseInt(s.nextLine());
				if(tmp != 1 && tmp !=2) {
					System.out.println("1,2 번 중 하나만 선택해주십시오"); 
					break;
				} else if(tmp==1) {
					menu += "HOT";
				} else if(tmp==2) {
					price += 500;
					menu += "ICE";
				}
				
				
				System.out.print("사이즈 (1.레귤러 / 2.라지): ");
				size = Integer.parseInt(s.nextLine());
				if(size != 1 && size !=2) {
					System.out.println("1,2 번 중 하나만 선택해주십시오"); 
					break;
				} else if(size==1) {
					menu += "아메리카노 (Regular)";
				} else if(size==2) {
					price += 500;
					menu += "아메리카노 (Large)";
				}
				System.out.println("== 커피 주문 내역 ==");
				for(int i=1; i<=cnt; i++) {
					System.out.println(i + ". " + menu + " - " + price + "원");
				}
				cof_counter += "║  " + menu + " - " + price + "원 * " + cnt + "\n";
				total += cnt*price;
				System.out.println("총 금액 : " + cnt*price + "원");
				break;
			}
			case 2: {
				int dis = 0;
				price = 0;
				menu="";
				System.out.print("주문 수량: ");
				cnt = Integer.parseInt(s.nextLine());
				System.out.print("디저트 종류(케이크/쿠키/마카롱): ");
				menu = s.nextLine();
				
				if(menu.equals("케이크")) {
					menu = "케이크";
					price = 6000;
				}
				if(menu.equals("쿠키")) {
					menu = "쿠키";
					price = 3000;
				}
				if(menu.equals("마카롱")) {
					menu = "마카롱";
					price = 2500;
				}
				else System.out.println("그런 메뉴는 없습니다.");
				
				System.out.println("== 디저트 주문 내역 ==");
				for(int i=1; i<=cnt; i++) {
					System.out.println(i + ". " + menu + " - " + price + "원");
				}
				if(cnt >= 3) {
					dis = cnt*price/10;
					System.out.println("3개 이상 구매 할인(10%) - " + dis + "원");
					des_counter += "║  " + menu + " - " + price + "원 * " + cnt + "(할인가 10% 적용)\n";
					total += cnt*price*9/10;
				} else {
					des_counter += "║  " + menu + " - " + price + "원 * " + cnt + "\n";
					total += cnt*price;
				}
				System.out.println("총 금액 : " + (price*cnt-dis) + "원");
				
				break;
			}
			case 3: {
				System.out.println("\n╔═══════════════════════════════════════╗");
                System.out.println("║            📜 영 수 증 📜                ║");
                System.out.println("╠═══════════════════════════════════════╣");
                System.out.println(cof_counter);
                System.out.println(des_counter);
                System.out.println("║  총 합계 : "+ total + "원      			║");
                System.out.println("║  스마트 카페에서 구매해주셔서      		║");
                System.out.println("║  감사합니다!                        	║");
                System.out.println("╚═══════════════════════════════════════╝\n");
			}
			case 4: {
				System.out.println("이용해주셔서 감사합니다.");
				run = false;
				break;
			}
			
			default: System.out.println("1, 2, 3, 4 중 하나 선택");
			}
		}
	}
}





//ice, large = 500원+