
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import entity.Member;
import util.DbConnection;

public class MemberDao {

    Connection conn = DbConnection.getDb();

    public void add(Member member) {

        try {

            String sql =
                "insert into member(name,username,password,phone) values(?,?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, member.getName());
            ps.setString(2, member.getUsername());
            ps.setString(3, member.getPassword());
            ps.setString(4, member.getPhone());

            ps.executeUpdate();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public List<Member> selectAll() {

        List<Member> list = new ArrayList<>();

        try {

            String sql = "select * from member";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                Member m = new Member();

                m.setId(rs.getInt("id"));
                m.setName(rs.getString("name"));
                m.setUsername(rs.getString("username"));
                m.setPassword(rs.getString("password"));
                m.setPhone(rs.getString("phone"));

                list.add(m);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
