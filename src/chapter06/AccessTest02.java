package chapter06;

public class AccessTest02 {
	
	private int aa; //접근지정자로 현재 클래스에서만 사용 가능
	public int bb; //공용
	int cc; //public이 생략된거
	
	//생성자 생략
	
	//메서드
	public void setAa(int aa) {
		this.aa = aa;
	}

	public void setBb(int bb) {
		this.bb = bb;
	}

	public void setCc(int cc) {
		this.cc = cc;
	}
	
	public void Disp() {
		System.out.println("aa:" + aa + " bb:" + bb + " cc:" + cc);
	}
	
	
	public static void main(String[] args) {
		AccessTest02 obj = new AccessTest02();
		AccessTest02 obj2 = new AccessTest02();
		
		obj.setAa(20);
		System.out.println(obj.aa);
		obj.setBb(50);
		System.out.println(obj.bb);
		obj.setCc(30);
		System.out.println(obj.cc);
		
		obj2.Disp();

	}

}
