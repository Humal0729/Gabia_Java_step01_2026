package Chapter03.forTest;

public class For09 {

	public static void main(String[] args) {
			//연필
			System.out.println("=== 연필 ===");
			for(int j=1; j<=5; j++) {
				int pen = 500;
				System.out.println("연필 " + j + "개: " + j*pen + "원");
			}
			System.out.println();
			
			System.out.println("=== 공책 ===");
			for(int k=1; k<=5; k++) {
				int book = 1000;
				System.out.println("공책 " + k + "개: " + k*book + "원");
			}
			System.out.println();
			
			System.out.println("=== 지우개 ===");
			for(int l=1; l<=5; l++) {
				int ers = 300;
				System.out.println("지우개 " + l + "개: " + l*ers + "원");
			}
			System.out.println();
		}
	}

