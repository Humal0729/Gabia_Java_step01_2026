package chapter06;

public class TakeTrans08 {

	public static void main(String[] args) {
		StdInfo stJames = new StdInfo("James", 20000);
		StdInfo stTom = new StdInfo("Tom", 23000);
		
		Bus b100 = new Bus(100);
		stJames.takeBus(b100);
		
		stJames.ShowInfo();
		b100.showInfo();
		
		System.out.println("=========================");
		
		Bus b999 = new Bus(999);
		stTom.takeBus(b999);
		
		stTom.ShowInfo();
		b999.showInfo();
		
		System.out.println("=========================");
		
		Subway S3 = new Subway("3");
		stJames.takeSubway(S3);
		
		stJames.ShowInfo();
		S3.showInfo();
		
		System.out.println("=========================");
		
		Subway S2 = new Subway("2");
		stTom.takeSubway(S2);
		
		stTom.ShowInfo();
		S2.showInfo();
	}

}
