package Chapter03.forTest;

public class For06 {

	public static void main(String[] args) {
		int i=0, sum=0;
		
		for(i=0;i<=100;i++) {
			if(i%3==0) {
				sum+=i;
				System.out.println(i + " " + sum);
			}
		}
		System.out.println(sum);
	}

}
