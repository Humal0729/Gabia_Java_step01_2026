package Chapter03.ifTest;

import javax.swing.JOptionPane;

public class If_06 {

	public static void main(String[] args) {
		String ID = "Soldesk";
		int PW = 251216;
		
		String id = JOptionPane.showInputDialog("아이디 : ");
		if(ID.equals(id)) {
			int pw = Integer.parseInt(JOptionPane.showInputDialog("패스워드 : "));
			if(PW==pw) {
				System.out.println("로그인 성공");
			} else System.out.println("비밀번호 불일치");
		}else System.out.println("아이디 없음");
	}

}
