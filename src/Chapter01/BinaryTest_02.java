package Chapter01;

public class BinaryTest_02 {

	public static void main(String[] args) {
		
		/*
		 변수선언 타입
		 	- 카멜 : 첫자는 소문자, 중간단어의 시작을 대문자로
		 	- 파스칼 : 첫자만 대문자, 나머지 소문자
		 */
		int num = 10; //10진수
		int bNum = 0B1000; //2진수
		int oNum = 010; //8진수
		
		System.out.println("10진수 : " + num);
		System.out.println("2진수 : " + bNum);
		System.out.println("8진수 : " + oNum);
		System.out.println("------------------------");
		
		int bNum2 = 0B10000; // 16
		int hNum = 0x10; //16진수
		
		System.out.println("2진수 : " + bNum2);
		System.out.println("16진수 : " + hNum);
	}

}
