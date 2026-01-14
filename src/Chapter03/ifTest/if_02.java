package Chapter03.ifTest;

import javax.swing.JOptionPane;

public class if_02 {

	public static void main(String[] args) {
		// 10배수 판단
		
		int dat;
		dat = Integer.parseInt(JOptionPane.showInputDialog("값을 입력: "));
		
		if(dat % 10 == 0) {
			System.out.println(dat+"은 10의 배수입니다.");
		}else {
			System.out.println(dat+"은 10의 배수아닙니다.");
		}
	}

}
