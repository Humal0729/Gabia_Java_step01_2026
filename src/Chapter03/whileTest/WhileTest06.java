package Chapter03.whileTest;

import java.util.Scanner;

public class WhileTest06 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int num, cnt=0, sum=0;
		double avg;
		
		while(true) {
			System.out.print("숫자 입력(0입력시 중지): ");
			num = s.nextInt();
			
			if(num==0) break;
			else {
				cnt += 1;
				sum += num;
			}
			
		}
		avg=sum/(double)cnt;
		System.out.printf(cnt+"개의 숫자의 합:" +sum+ ", 평균:%.3f", avg);

	}

}
