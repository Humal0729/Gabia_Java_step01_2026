package chapter06;

public class TeamGroup {
	TeamMember05 member[] = new TeamMember05[6];
	TeamMember05 member1[] = new TeamMember05[6];
	
	public void init() {
		member[0] = new TeamMember05("조장", "남");
		member[1] = new TeamMember05("부팀장", "여");
		member[2] = new TeamMember05("팀원1", "여");
		member[3] = new TeamMember05("팀원2", "남");
		member[4] = new TeamMember05("팀원3", "남");
		member[5] = new TeamMember05("팀원4", "남");
		
		member[0].mPhone="010-2424-1212";
		
	}
	
	public void Disp() {
		for(int i=0; i<member.length; i++) {
			System.out.println("성명: " + (member[i].getName()));
			System.out.println("성별: " + (member[i].getGender()));
		}
	}

}
