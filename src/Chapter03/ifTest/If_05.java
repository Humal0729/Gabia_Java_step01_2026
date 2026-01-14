package Chapter03.ifTest;

import javax.swing.JOptionPane;

public class If_05 {

	public static void main(String[] args) {
		int num1, num2;
		
		num1 = Integer.parseInt(JOptionPane.showInputDialog("값 1: "));
		num2 = Integer.parseInt(JOptionPane.showInputDialog("값 2: "));
		
		if(num1 > num2) {
			System.out.println("1번이 더 크다.");
		}else if(num1 < num2) {
			System.out.println("2번이 더 크다.");
		}else if(num1 == num2) {
			System.out.println("두 수는 같다.");
		}else {
			System.out.println("다시.");
		}
	}

}
