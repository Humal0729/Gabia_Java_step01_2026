package Chapter03.ifTest;

import javax.swing.JOptionPane;

public class If_03 {

	public static void main(String[] args) {
		char grade = 'N';
		int score;
		
		score = Integer.parseInt(JOptionPane.showInputDialog("Java 점수: "));
		
		if(score > 100 || score < 0) {
			System.out.println("없는 점수입니다.");
		} else if(score >= 90) {
			grade = 'A';
			System.out.println("최우수 학생입니다.");
		} else if(score >= 80){
			grade = 'B';
			System.out.println("우수 학생입니다.");
		} else if(score >= 70){
			grade = 'C';
		} else if(score >= 60){
			grade = 'D';
		} else{
			grade = 'F';
		} 
		
		System.out.println("점수는 : " + grade);
		
		
	}

}
