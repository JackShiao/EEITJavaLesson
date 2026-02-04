package tw.brad.h1.tutor;

import java.util.List;

import tw.brad.h1.dao.MemberDAO;
import tw.brad.h1.entity.Member;
import tw.brad.h1.entity.MemberInfo;

public class Brad10 {
    public static void main(String[] args) {
        MemberDAO dao = new MemberDAO();

        List<Member> members = dao.findAll();
        for (Member member : members) {
            System.out.printf("%d. %s(%s)\n", member.getId(), member.getName(), member.getEmail());
            MemberInfo mi = member.getMemberInfo();
            if (mi != null) {
                System.out.printf("\t%s:%s\n", mi.getBirthday(), mi.isMale()?"Male":"Female");
            }
        }
    }
}
