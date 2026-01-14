package chapter06;

public class StudentMain {

	public static void main(String[] args) {
		//이름, 주소를 입력 후 출력 student1
		Student07 student1 = new Student07();
		student1.studentName = "구슬";
		student1.address = "연신내";
		student1.showStudentInfo();
		
		//생성자를 이용한 이름,주소 초기화 student2
		Student07 student2 = new Student07("박혁환", "은평구");
		student2.showStudentInfo();
		
		// getter setter로 초기화 student3
		Student07 student3 = new Student07();
		student3.setStudentName("사람");
		student3.setAddress("역촌");
		System.out.print(student3.getStudentName() + ", ");
		System.out.println(student3.getAddress());
		

	}

}
