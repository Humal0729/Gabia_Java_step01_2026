package chapter06;

public class StudentInfo06 {
	int studentID, grade;
	private String studentName;
	String address;
	
	public StudentInfo06() {
		
	}
	
	public StudentInfo06(int studentID,  String studentName,int grade, String address) {
		this.studentID = studentID;
		this.studentName = studentName;
		this.grade = grade;
		this.address = address;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	

}
