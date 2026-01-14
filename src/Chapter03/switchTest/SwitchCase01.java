package Chapter03.switchTest;

public class SwitchCase01 {

	public static void main(String[] args) {
		int ranking = 5;
		char medalColor;
		
		switch (ranking) {
		case 1: {
			medalColor = '금';
			break;
		}
		case 2: {
			medalColor = '은';
			break;
		}
		case 3: {
			medalColor = '동';
			break;
		}
		default:
			medalColor = 'X';
		}
		System.out.println(ranking + "등의 메달: " + medalColor);
	}

}
