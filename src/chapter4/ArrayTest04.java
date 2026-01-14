package chapter4;

import javax.swing.JOptionPane;

public class ArrayTest04 {

	public static void main(String[] args) {
		String str[] = {"홍길동", "김유신", "장길산", "이순신"};
		String result = "";
		
		for(int i=0; i<str.length; i++) {
			result += str[i]+"\t";
		}
		System.out.println(result);
		JOptionPane.showMessageDialog(null, "[영웅]\n" + result);

	}

}
