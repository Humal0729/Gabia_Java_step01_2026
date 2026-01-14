package Chapter03.forTest;

public class For04 {

	public static void main(String[] args) {
		System.out.println("1~100 홀수의 합");
		
		int num;
		int total=0;
		
		for(num=0;num<101;num++) {
			System.out.print(num + " ");
			if(num%2==0) {
				continue;
			} else {
				total+=num;
			}
		}
		System.out.println(total);

}
}
