package Chapter01;

public class ExplicitConversion_10 {

	public static void main(String[] args) {
		int iNum = 100;
		byte bNum = (byte)iNum;
		System.out.println(bNum);
		
		int iNum2 = 1000;
		byte bNum2 = (byte)iNum2;
		System.out.println(bNum2);	//손실값
		
		double dNum1=1.2;
		float fNum=0.9f;
		
		int iNum3 = (int)(dNum1 + fNum);
		System.out.println(iNum3);
	}

}
