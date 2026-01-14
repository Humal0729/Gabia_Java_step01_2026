package Chapter01;

public class BinaryTest_03 {

	public static void main(String[] args) {
		/* 
		 byte -> 1바이트, 2의 8승(-128 ~ 127)
		 short -> 2바이트, 2의 16승 (-32,768 ~ 32,767)
		 int -> 4바이트, 약 42억
		 long -> 8바이트, 약 18경
		 */
		
		byte myByte = 100;
		short myShort = 20000;
		int myInt = 100000000;
		long myLong = 900000000000L;
		
		System.out.println("byte : " + myByte);
		System.out.println("short : " + myShort);
		System.out.println("int : " + myInt);
		System.out.println("long : " + myLong);
		
		int result = myByte + myShort;
				
		System.out.println(((Object)(result)).getClass().getName());
		System.out.println("result : " + result);
	}

}
