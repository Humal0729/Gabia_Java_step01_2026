package chapter4;

public class ArrayTest05 {

	public static void main(String[] args) {
		char alpa[] = new char[26];
		char ch = 'A';
		
		for(int i=0; i<alpa.length; i++) {
			alpa[i] = ch;
			ch++;
			System.out.print(alpa[i] + ",");
		}

	}

}
