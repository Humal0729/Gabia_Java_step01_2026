package chapter05;

import java.awt.JobAttributes;

import javax.swing.JOptionPane;

public class FuncTest03 {
	
	public static void Display(String[] A) {
		String res = "";
		for(int i=0; i<A.length; i++) {
			res += A[i]+" ";
		}
		System.out.println(res);
		JOptionPane.showMessageDialog(null, res);
	}
	
	public void Display1(String[] A) {
		String res = "";
		for(int i=0; i<A.length; i++) {
			res += A[i]+" ";
		}
		System.out.println(res);
		JOptionPane.showMessageDialog(null, res);
	}

	public static void main(String[] args) {
		String str[] = { "Java", "Oracle", "JSP", "HTML5", "CSS", "SpringBoot" };
		FuncTest03 obj = new FuncTest03();
		
		Display(str);
		System.out.println();
		obj.Display1(str);

	}

}

/* 
Method Area(Static Area > Metaspace)
> static 변수 혹은 메서드
> 프로그램 실행 시 클래스 로딩 - JVM에 적재
> 객체 생성 없이 사용 가능

Heap Area(동적 메모리)
> new 키워드를 통해 생성 (객체와 배열)
> 인스턴스 변수
> close()로 소멸 생략이 가능

Stack Area
> 지역 변수, 메서드 호출, 매개변수
> 메서드 호출시 Stack Frame으로 작동
> 메서드 종료 시 자동 제거
*/