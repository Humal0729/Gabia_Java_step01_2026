package Chapter03.whileTest;

public class WhileTest03 {

	public static void main(String[] args) {
		//1~100 합
		int i=1;
		int sum=0;
		
		while(i<=100) {
			sum+=i;
			System.out.println(i + "까지의 합: " + sum);
			i++;
		}
	}

}
