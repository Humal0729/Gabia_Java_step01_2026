package chapter4;

public class ArrayTest06 {

	public static void main(String[] args) {
		/*
		 * for이용 score점수 출력 => 
		score[0]: 98 sum변수방에 점수 누적 avg변수방 선언후 평균 출력(단 실수타입)
		 */
		int score[] = {98,90,87};
		int sum=0;
		double avg=0;
		
		for(int i=0; i<score.length; i++) {
			System.out.print(score[i]+"\s");
			sum += score[i];
			avg = (double)sum/(i+1);
		}
		System.out.printf("\n총합: " + sum + ", 평균: %.3f", avg);

	}

}
