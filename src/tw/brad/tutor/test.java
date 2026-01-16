package tw.brad.tutor;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;
import java.util.Scanner;

import tw.brad.apis.BCrypt;
import tw.brad.apis.Member;

public class test {
	private static final String URL = "jdbc:mysql://localhost:3306/iii";
	private static final Properties prop = new Properties();
	private static final String USER = "root";
	private static final String PASSWD = "root";
	private static final String SQL_LOGIN = """
			SELECT id, email, passwd, name
			FROM member
			WHERE email = ?
			""";
	
	private static final String SQL_UPDATE = """
			UPDATE member
			SET passwd = ?
			WHERE id = ?
			""";

	public static void main(String[] args) {
		
		prop.put("user", USER);
		prop.put("password", PASSWD);
		
		
		// Homework
		// 1. Login
		Member member = login();
		if (member != null) {
			System.out.printf("Welcome, %s\n", member.getName());
//			System.out.printf("您的帳號編號為: %s 號\n", member.getId());
			// 2. Change Password
			boolean isOK = chPasswd(member);
			if (isOK) {
				System.out.printf("您好, %s, 密碼已變更成功\n", member.getName());
			}else {
				System.out.println("密碼更改失敗");
			}
		}		
	}
		
		
    	//---------------------------------------
		
	
	static Member login() {		
		System.out.println("Member Login");
		Scanner scanner = new Scanner(System.in);
		System.out.println("Email: ");
		String email = scanner.nextLine();
		System.out.println("Password: ");
		String passwd = scanner.nextLine();
		
		try(Connection conn = DriverManager.getConnection(URL, prop);
				PreparedStatement pstmt = conn.prepareStatement(SQL_LOGIN)) {
			pstmt.setString(1, email);
			ResultSet rs = pstmt.executeQuery();
			if (rs.next()) {
				if(BCrypt.checkpw(passwd, rs.getString("passwd"))) {
//				if(passwd.equals(rs.getString("passwd"))) {
					Member member = new Member(
							rs.getLong("id"),
							rs.getString("email"),
							rs.getString("passwd"),
							rs.getString("name"));	
					return member;
				}else {
					System.out.println("密碼錯誤!");
				}
			}else {
				System.out.println("資料錯誤，請確認輸入內容以及資料庫!");
			}
			
		} catch (Exception e) {
			System.out.println(e);
		}
		return null;
	}
	
	
	static boolean chPasswd(Member member) {
        Scanner scanner = new Scanner(System.in);
		System.out.println("Change Passwd: ");
		String chPasswd = scanner.nextLine();
		String regex = "^(?=.*\\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?]).{8,}$";
		
		if (chPasswd.matches(regex)) {
			try(Connection conn = DriverManager.getConnection(URL, prop);
					PreparedStatement pstmt = conn.prepareStatement(SQL_UPDATE)) {
				pstmt.setString(1, BCrypt.hashpw(chPasswd, BCrypt.gensalt()));
//			System.out.println(BCrypt.hashpw(chPasswd, BCrypt.gensalt()));
				pstmt.setLong(2, member.getId());
//			System.out.println(member.getId());
				pstmt.executeUpdate();
				return true;
			} catch (Exception e) {
				System.out.println(e);
			}
		}else {
			System.out.println("密碼錯誤，請輸入要更改的密碼!");
		}
		return false;
	}

}
