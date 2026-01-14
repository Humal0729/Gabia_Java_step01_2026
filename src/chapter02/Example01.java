package chapter02;

public class Example01 {

	public static void main(String[] args) {
		// 534개의 책(books)을 학생(students) 30명에게 똑같은 갯수로 나눠줄 때,
		// 학생당 몇개씩 가지고, 최종적으로 몇개 남는지 구해보기
		
		int book = 534;
		int stu = 30;
		
		int per, remain;
		
		per = book / stu;
		remain = book % stu;
		
		System.out.print("인당 " + per + "개의 책을 나눠 가지고, ");
		System.out.println(remain + "개의 책이 남는다.");
	}

}
