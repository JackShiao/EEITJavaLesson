package tw.brad.tutor;

import java.util.List;

import tw.brad.apis.Member;
import tw.brad.apis.MemberDAO;
import tw.brad.apis.MemberDAOimpl;

public class Brad18 {

    public static void main(String[] args) {
        MemberDAO dao = new MemberDAOimpl();

        Member member = new Member();
        member.setEmail("test@brad.tw");
        member.setPasswd("12345678");
        member.setName("泰斯特");

        try {
            if (dao.addMember(member)) {
                System.out.println("OK1");
            }else {
                System.out.println("XX1");
            }
        }catch (Exception e) {
            System.out.println(e);
        }

        // try {
        //     Member member = dao.findById(3);
        //     System.out.println(member.getEmail() + ":" + member.getName());
        // } catch (Exception e) {
        //     System.out.println(e);
        // }

        // try {
        //     if (dao.deleteMember(30)) {
        //         System.out.println("DELETE success");
        //     }else {
        //         System.out.println("DELETE fail");
        //     }
        // } catch (Exception e) {
        //     System.out.println(e);
        // }

        // try {
        //     Member member = dao.findById(2);
        //     System.out.println(member.getEmail() + ":" + member.getName());
        //     member.setEmail("tony@brad.tw");
        //     member.setPasswd("12345678");
        //     if (dao.updateMember(member)) {
        //         System.out.println("OK3");
        //     }else {
        //         System.out.println("XX3");
        //     }
        // } catch (Exception e) {
        //     System.out.println(e);
        // }

        // try {
        //     List<Member> members = dao.findAll();
        //     for (Member member : members) {
        //         System.out.printf("%d:%s:%s\n", member.getId(), member.getName(), member.getEmail());
        //     }
        // } catch (Exception e) {
        //     e.printStackTrace();
        // }


    }
    
}
