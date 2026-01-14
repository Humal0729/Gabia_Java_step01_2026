package chapter02;

public class ArithTest_05 {

	public static void main(String[] args) {
		// 전위연산
		System.out.println("===전위연산===");
		int gameScore = 150;
		
		//#1 ++gameScore => lsScore = gameScore + 1;
		int lsScore1 = ++gameScore;
		System.out.println(lsScore1);
		
		//#2 --gameScore => lsScore = gameScore - 1;
		int lsScore2 = --gameScore;
		System.out.println(lsScore2);
		
		
		// 후위연산
		System.out.println("===후위연산===");
		
		//#3 gameScore++ => lsScore = gameScore + 1;
		int lsScore3 = gameScore++;
		System.out.println(lsScore3);
		System.out.println(gameScore);
		
		//#4 gameScore-- => lsScore = gameScore - 1;
		int lsScore4 = gameScore--;
		System.out.println(lsScore4);
		System.out.println(gameScore);
		
	}

}
