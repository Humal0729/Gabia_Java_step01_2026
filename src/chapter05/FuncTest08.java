package chapter05;

public class FuncTest08 {

	//멤버 변수
	int a;
	
	//생성자(디폴트 생성자는 생략 가능)
	public FuncTest08() {
		
	}
	
	//오버로딩
	public void getResult(int n) {
		System.out.println(n + "은 int입니다.");
	}
	public void getResult(char n) {
		System.out.println(n + "은 char입니다.");
	}
	public void getResult(String n) {
		System.out.println(n + "은 String입니다.");
	}
	public void getResult(int n, String str) {
		System.out.println(n + "은 int이고, " + str + "은 String입니다.");
	}
}
