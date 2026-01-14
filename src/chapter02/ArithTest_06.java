package chapter02;

public class ArithTest_06 {

	public static void main(String[] args) {
		int a, b, c;
		a=10;
		b=20;
		c=3;
		
		//전위연산 a=a+1 => ++a, a+=1;
		System.out.println(++a);
		
		//후위연산
		System.out.println(a++);
		System.out.println(a);
		System.out.println("----------------------------");
		
		System.out.println(c++);
		System.out.println(c);
		System.out.println("----------------------------");
		
		System.out.println("++a + b++: " + (++a + b++));
		System.out.println(b);
		System.out.println("----------------------------");
		
		System.out.println(++a);
		System.out.println(b++);
		System.out.println(b);
		System.out.println((++a + b++));
		System.out.println("----------------------------");
	}

}
