package chapter06;

public class TeamMain {

	public static void main(String[] args) {
		TeamGroup team = new TeamGroup();
		
		team.init();
		team.Disp();
		
		System.out.println();
		TeamMember05 t = new TeamMember05();
		
		t.setmName("야호");
		System.out.println("팀장: " + t.getmName());

	}

}
