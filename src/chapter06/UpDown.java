package chapter06;

import java.util.Random;

public class UpDown {
	private int cnt=0;
	private int num;
	
	
	public UpDown() {
		num = (int)(Math.random()*50)+1;
	}
	
	
	public String UpDownTest(int input) {
		cnt++;
		if(input>num) System.out.println("DOWN");
		else if(input<num) System.out.println("UP");
		else {
			System.out.println(cnt + "회 만에 정답");
			return "그만";
		}
		return "계속";
	}


	public int getNum() {
		return num;
	}
	
	

}
