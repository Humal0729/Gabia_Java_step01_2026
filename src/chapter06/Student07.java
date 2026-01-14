package chapter06;

public class Student07 {
	public static final int studentID = 1000;
	public String studentName;
	int grade;
	String address;
	
	public Student07() {
		
	}

	public Student07(String studentName, String address) {
		this.studentName = studentName;
		this.address = address;
	}

	public static int getStudentid() {
		return studentID;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public int getGrade() {
		return grade;
	}

	public void setGrade(int grade) {
		this.grade = grade;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public void showStudentInfo() {
		System.out.println(studentName + ", " + address);
	}
	
	
	

}
