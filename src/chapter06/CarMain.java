package chapter06;

public class CarMain {

	public static void main(String[] args) {
		Car04 myCar = new Car04();
		
		System.out.println("제조사: " + myCar.company);
		System.out.println("모델명: " + myCar.model);
		System.out.println("차색상: " + myCar.color);
		System.out.println("최고속도: " + myCar.maxSpeed);
		System.out.println("현재속도: " + myCar.speed);
		
		myCar.speed = 60;
		System.out.println("현재속도: " + myCar.speed);

	}

}
