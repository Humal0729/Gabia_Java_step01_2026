package Chapter03.forTest;

public class For01 {

	public static void main(String[] args) {
		int sum=0;
		System.out.println("1부터 10까지: ");
		for(int i=1; i<11; i++) {
			System.out.print(i + " ");
		}
		
		System.out.println("");
		
		for(int k=1; k<11; ++k) {
			System.out.print(k + " ");
		}
		System.out.println("");
		
		for(int j=0; j<=10; ++j) {
			sum+=j;
			System.out.println("J값: " + j + ", 합: " + sum);
		}
	}

}
