package tw.brad.h1.tutor;

import tw.brad.h1.dao.MemberDAO;
import tw.brad.h1.entity.Member;
import tw.brad.h1.entity.MemberInfo;
import tw.brad.h1.utils.BCrypt;

public class Brad07 {
    public static void main(String[] args) {
        MemberDAO dao = new MemberDAO();

        Member member = new Member();
        member.setEmail("brad@iii.tw");
        member.setName("BradIII");
        member.setPasswd(BCrypt.hashpw("12345678", BCrypt.gensalt()));

        MemberInfo info = new MemberInfo();
        info.setBirthday("1999-01-02");
        info.setMale(false);

        member.setMemberInfo(info);
        
        dao.addMember(member);


    }
}
