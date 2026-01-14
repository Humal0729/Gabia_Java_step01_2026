package chapter4;

import java.util.Scanner;

public class Example04 {

	public static void main(String[] args) {
		// 학생수을 입력받아, 점수를 입력하고 점수리스트를 출력하고 총점과 평균을 분석하는 프로젝트
		
		boolean run = true;
		int stdNum = 0, menu = 0;
		int score[] = null;
		Scanner s = new Scanner(System.in);
		
		
		while(run) {
			System.out.println("-----------------------------------------------");
			System.out.println("1.학생수 | 2.점수입력 | 3.점수리스트 | 4.분석 | 5.종료");
			System.out.println("-----------------------------------------------");
			System.out.print("선택> ");
			menu = Integer.parseInt(s.nextLine());
			
			switch (menu) {
			case 1: {
				System.out.print("학생 수 입력: ");
				stdNum = Integer.parseInt(s.nextLine());
				score = new int[stdNum];
				break;
			}
			case 2: {
				for(int i=0; i<stdNum; i++) {
					System.out.print((i+1) + "번 학생 점수 입력: ");
					score[i] = Integer.parseInt(s.nextLine());
				}
				break;
			}
			case 3: {
				for(int j=0; j<stdNum; j++) {
					System.out.print((j+1) + "번 학생 점수: " + score[j]);
					System.out.println();
				}
				break;
			}
			case 4: {
				int max=0, sum=0;
				double avg=0;
				for(int i=0; i<stdNum; i++) {
					sum += score[i];
					if(max<score[i]) max=score[i];
				}
				avg = (double)sum/stdNum;
				System.out.println("최고점 : " + max);
				System.out.println("총점 : " + sum);
				System.out.printf("평균 : %.1f", avg);
				System.out.println();
				break;
			}
			case 5: {
				System.out.println("종료");
				run = false;
				break;
			}
			default: System.out.println("1~5까지만");
			}
		}

	}

}
