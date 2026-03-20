package tw.brad.tutor;

import tw.brad.apis.BCrypt;

public class Brad09 {
	public static void main(String[] args) {
		String passwd = "12345678";
		String hashPasswd = BCrypt.hashpw(passwd, BCrypt.gensalt());
		System.out.println(hashPasswd);
		System.out.println(hashPasswd.length());
		
		System.out.println("---------------");
		String input = new String("12345678");
		if (BCrypt.checkpw("12345678", hashPasswd)) {
			System.out.println("OK");
		}else {
			System.out.println("XX");
		}
	}
}
