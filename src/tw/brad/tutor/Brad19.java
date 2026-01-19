package tw.brad.tutor;

import java.util.Scanner;

import tw.brad.apis.Member;
import tw.brad.apis.MemberDAO;
import tw.brad.apis.MemberDAOimpl;

public class Brad19 {

    public static void main(String[] args) {
        System.out.println("Member Login");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Email:");
        String email = scanner.next();
        System.out.println("Password:");
        String passwd = scanner.next();

        MemberDAO dao = new MemberDAOimpl();
        try {
            Member member = dao.login(email, passwd);
            if (member != null) {
                System.out.printf("Welcome, %s", member.getName());
            } else {
                System.out.println("Login Failure");
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

}
