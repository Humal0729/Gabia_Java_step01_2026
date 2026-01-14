package chapter05;

public class FuncTest04 {
	
	public int channelUp(int volume) {
		System.out.println("현재 볼륨은 " + volume + "입니다");
		System.out.println("볼륨 업");
		
		return volume + 2;
	}
	
	public void channelDown(int volume) {
		System.out.println("현재 볼륨에서 " + volume + "만큼 내립니다");
		System.out.println("볼륨 다운");
		
	}

	
	public static void main(String[] args) {
		int vol=5;
		FuncTest04 tv = new FuncTest04();
		int v = tv.channelUp(vol);
		System.out.println("현재 볼륨: " + v);
		tv.channelDown(vol);

	}

}
