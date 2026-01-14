package chapter06;

public class Bus {
	int busNumber;
	int passengerCount;
	int money;
	
	public Bus() {
		
	}
	
	public Bus(int busNumber) {
		this.busNumber = busNumber;
	}
	
	public void take(int money) {
		this.money += money;
		passengerCount++;
	}
	
	public void showInfo() {
		System.out.print(busNumber + "번 버스: ");
		System.out.print(passengerCount + "명의 승객, ");
		System.out.println(money + "원의 수익");
	}
	

}
