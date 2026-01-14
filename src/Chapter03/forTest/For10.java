package Chapter03.forTest;

public class For10 {

	public static void main(String[] args) {
		String name = "";
		int gold = 0, total = 0;
		
		for(int i=1; i<=3; i++) {
			
			switch (i) {
			case 1: {
				name = "전사";
				gold = 1000;
				break;
			}
			case 2: {
				name = "마법사";
				gold = 1500;
				break;
			}
			case 3: {
				name = "궁수";
				gold = 1200;
				break;
				}
			}
			
			System.out.println("=== " + name + "===");
			
			for(int level=1; level<=4; level++) {
				total += gold * level;
				
				System.out.print("레벨 " + level + " -> " + (level+1) + ": " + gold*level + "골드, ");
				System.out.println("누적: " + total);
			}
			System.out.println(name + "총 골드 획득: " + total + "\n");
			total = 0;
			
		}
		System.out.println("게임 끝! 모험을 즐기세요!");
	}

}
