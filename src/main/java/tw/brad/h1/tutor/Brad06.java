package tw.brad.h1.tutor;

import java.util.List;

import tw.brad.h1.dao.MemberDAO;
import tw.brad.h1.entity.Member;
import tw.brad.h1.utils.BCrypt;

public class Brad06 {
    public static void main(String[] args) {
        Member m1 = new Member();
        m1.setEmail("test3@brad.tw");
        m1.setPasswd(BCrypt.hashpw("12345678", BCrypt.gensalt()));
        m1.setName("Test3");

        MemberDAO dao = new MemberDAO();
        // dao.addMember(m1);

        Member m2 = dao.findById(12);
        if (m2 != null) {
            dao.delMember(m2);
        }else{
            System.out.println("----查無資料，無法刪除----");
        }

        List<Member> members = dao.findAll();
        for (Member member : members) {
            System.out.println(member.getEmail());
        }
        System.out.println("-------------");
        List<Member> ms = dao.findByLike("克");
        for (Member member : ms) {
            System.out.println(member.getEmail() + ":" + member.getName());
        }

    }
}
