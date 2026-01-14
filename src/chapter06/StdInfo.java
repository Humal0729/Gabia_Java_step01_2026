package chapter06;

public class StdInfo {
	public String stName;
	public int grade, money;
	
	public StdInfo() {
		
	}
	
	public StdInfo(String stName, int money) {
		this.stName = stName;
		this.money = money;
	}
	
	public void takeBus(Bus bus) {
		bus.take(1400);
		this.money -= 1400;
	}
	public void takeSubway(Subway subway) {
		subway.take(1800);
		this.money -= 1800;
	}
	
	public void ShowInfo() {
		System.out.println(stName + " 학생의 잔액: " + money);
	}

}
