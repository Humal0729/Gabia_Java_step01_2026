package chapter4;

import javax.swing.JOptionPane;

public class TwoDimension08 {

	public static void main(String[] args) {
		int javaSc[][] = new int[2][3];
		for(int i=0; i<javaSc.length; i++) {
			for(int j=0; j<javaSc[i].length; j++) {
				int Sc = Integer.parseInt(JOptionPane.showInputDialog("Java 점수"));
				javaSc[i][j] = Sc;
				System.out.println("JavaScore["+i+"]["+j+"]: " + javaSc[i][j]);
			}
		}

	}

}
