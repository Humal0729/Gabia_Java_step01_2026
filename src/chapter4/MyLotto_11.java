package chapter4;

import java.util.Random;

import javax.swing.JOptionPane;

public class MyLotto_11 {

	public static void main(String[] args) {
		int number, cnt=0;
		int lotto[] = new int[6];
		
		System.out.println("========이번주 로또 예상번호========");
		number = Integer.parseInt(JOptionPane.showInputDialog("원하는 로또 구매횟수를 입력하세요"));
		
		while(number>cnt) {
			System.out.println((cnt+1) + "번째 추첨");
			
			outer:for(int i=0; i<lotto.length; i++) {
				lotto[i] = new Random().nextInt(45)+1;
				
				for(int j=0; j<i; j++) {
					if(lotto[j]==lotto[i]) {
						i--;
						continue outer;
					}
			}
			System.out.print(lotto[i] + " ");
		}
			System.out.println();
			cnt++;
	}
	}
}
