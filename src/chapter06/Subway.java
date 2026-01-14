package chapter06;

public class Subway {
	String lineNumber;
	int passengerCount;
	int money;
	
	public Subway() {
		
	}
	
	public Subway(String lineNumber) {
		this.lineNumber = lineNumber;
	}
	
	public void take(int money) {
		this.money += money;
		passengerCount++;
	}
	
	public void showInfo() {
		System.out.print(lineNumber + "호선: ");
		System.out.print(passengerCount + "명의 승객, ");
		System.out.println(money + "원의 수익");
	}
	

}
