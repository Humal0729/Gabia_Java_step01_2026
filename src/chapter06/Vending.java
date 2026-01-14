package chapter06;

public class Vending {
	private Can[] can = new Can[5];
	private int money;
	private int ifcan=0;
	
	public void init() {
		can[0] = new Can("환타", 1000);
		can[1] = new Can("사이다", 1200);
		can[2] = new Can("오렌지쥬스", 1100);
		can[3] = new Can("바나나우유", 1400);
		can[4] = new Can("콜라", 1000); 
	}
		
	public void showCans(int m) {
		money = m;
		for(int i=0; i<can.length; i++) {
			if(can[i].getPrice() <= money) System.out.println(can[i].getCanName() + " 구매 가능");
			else System.out.println(can[i].getCanName() + " 구매 불가");
			}
	}
	
	public void outCan(String name) {
		for(int i=0; i<can.length; i++) {
			if(can[i].getCanName().equals(name)) {
				ifcan++;
				if(can[i].getPrice() > money) System.out.println("잔액 부족");
				else System.out.println("선택된 " + can[i].getCanName() + " 음료를 판매.\n잔액: " + (money - can[i].getPrice()));
			}
		}
		if(ifcan==0) System.out.println("그런 음료는 없음");
	}
	
}
