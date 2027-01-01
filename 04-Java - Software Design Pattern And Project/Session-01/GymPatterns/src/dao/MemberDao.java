
package dao;

import java.util.ArrayList;

public interface MemberDao {

    void addMember(Member m);

    ArrayList<Member> findAll();

    ArrayList<Member> findByCity(String city);
}
