package Chapter03.whileTest;

public class Example02 {

	public static void main(String[] args) {
		/*
		 * 5! -> 5x4x3x2x1 => n! -> n*(n-1)*(n-2)*(n-3)*(n-4)
		 */
		int num=5, sum=1;
		
		while(num>0) {
			sum = num * sum;
			num--;
		}
		System.out.println(sum);

	}

}
