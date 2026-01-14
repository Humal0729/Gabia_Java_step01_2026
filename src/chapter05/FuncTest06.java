package chapter05;

import java.util.Scanner;

public class FuncTest06 {
	
	public static String EduStep(int edu) {
		String step = "초급";
		
		switch (edu) {
		case 1: {
			step = "초급";
			break;
		}
		case 2: {
			step = "중급";
			break;
		}
		case 3: {
			step = "고급";
			break;
		}
		default:
			System.out.println("이상값");
		}
		
		return step;
	}

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int num = s.nextInt();
		String step = EduStep(num);
		
		System.out.println("현재 단계: " + step + "단계");

	}

}
