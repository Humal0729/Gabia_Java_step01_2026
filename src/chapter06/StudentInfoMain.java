package chapter06;

public class StudentInfoMain {

	public static void main(String[] args) {
		StudentInfo06 stC = new StudentInfo06(1004, "최백설", 1, "일산동구");
		System.out.println(stC.studentID);
		System.out.println(stC.grade);
		System.out.println(stC.address);
		System.out.println(stC.getStudentName());
		
		
		StudentInfo06 stK = new StudentInfo06();
		stK.setAddress("연신내");
		stK.setStudentName("김씨");
		
		System.out.println(stK.getStudentName());
		System.out.println(stK.getAddress());

	}

}
