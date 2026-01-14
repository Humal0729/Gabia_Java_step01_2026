package chapter05;

import java.util.Arrays;
import java.util.Random;

import javax.swing.JOptionPane;

public class MyLotto {

	public static void main(String[] args) {
		int number = Integer.parseInt(JOptionPane.showInputDialog("원하는 로또 구매횟수를 입력하세요"));
		int cnt = 0;
		System.out.println("==== 이번주 로또 예상번호 ====");

		while (number > cnt) {
			System.out.print("[" + (cnt + 1) + "]: ");
			int[] lotto = new int[6];
			int index = 0;
			
			while(index < 6) {
				int num = (int)(Math.random()*45)+1;
				
				//중복 체크
				if(contains(lotto, num) == false) lotto[index++] = num;
			}
			
			Arrays.sort(lotto);
			for(int num: lotto) {
				System.out.print(num + " ");
			}
			System.out.println();
			cnt++;
			
		}

	}
	
	public static boolean contains(int lotto[], int num) {
		for(int i: lotto) {
			if(i==num) return true;
		}
		return false;
	}
	
}
