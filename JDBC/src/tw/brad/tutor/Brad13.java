package tw.brad.tutor;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import tw.brad.apis.JdbcTool;
import tw.brad.apis.Member;
import tw.brad.apis.RowMapper;

public class Brad13 {

    public static void main(String[] args) {
        JdbcTool tool = new JdbcTool();
        String sql = """
                SELECT email, name
                FROM member
                """;
        
        List<Member> members = tool.query(sql, rs -> {
            Member member = new Member();
            member.setName(rs.getString("name"));
            member.setEmail(rs.getString("email"));
            return member;
        });

        members.forEach(System.out::println);





    }

    
}
