package Chapter03.switchTest;

public class SwitchCase05 {

	public static void main(String[] args) {
		int num = (int)(Math.random()*10);
		
		switch (num) {
		case 1,2,3: System.out.println("점수 먹기 실패");
		default: System.out.println("1점 획득");
		}
	}

}
