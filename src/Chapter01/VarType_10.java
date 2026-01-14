package Chapter01;

public class VarType_10 {

	public static void main(String[] args) {
		int i = 10;
		var n =5; // var 키워드를 통해 타입을 자동으로 추론
		var j =10.5;
		var str ="Gutten tag";
		System.out.println("i : " + i);
		System.out.println("n : " + n);
		System.out.println("j : " + j);
		System.out.println("str : " + str);
		
		//처음 지정된 타입으로 고정
		//x="halo" : 에러
	}

}
