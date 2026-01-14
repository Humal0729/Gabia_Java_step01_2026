package Chapter01;

public class ImplicitConversion_11 {

	public static void main(String[] args) {
		// 묵시적 형변환: 작은 메모리에서 큰 메모리로 자동으로 변환(byte->int)
		
		byte bNum = 10;
		int iNum = bNum;
		
		System.out.println(iNum);
		System.out.println(bNum);
		
		int iNum2 = 30;
		float fNum = iNum2;
		
		System.out.println(iNum2);
		System.out.println(fNum);
	}

}
