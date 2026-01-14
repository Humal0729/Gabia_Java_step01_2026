package chapter06;

public class MyDateMain {

	public static void main(String[] args) {
		MyDate03 date = new MyDate03();
		
		date.year = 2025;
		date.mon = 12;
		date.day = 30;
		
		System.out.println(date.year + "년 " + date.mon + "월 " + date.day + "일");

	}

}
