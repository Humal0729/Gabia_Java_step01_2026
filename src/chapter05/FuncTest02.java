package chapter05;

import javax.swing.JOptionPane;

public class FuncTest02 {
	
	public void sum(int num1, int num2) {
		int sum = num1+num2;
		System.out.println(sum);
	}

	public static void main(String[] args) {
		int a,b;
		
		a = Integer.parseInt(JOptionPane.showInputDialog("값1"));
		b = Integer.parseInt(JOptionPane.showInputDialog("값2"));
		
		FuncTest02 obj = new FuncTest02();
		obj.sum(a, b);
		

	}

}
