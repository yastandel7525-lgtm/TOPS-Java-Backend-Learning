
package dao;

import java.util.ArrayList;

public class MemberDaoMemory implements MemberDao {

    ArrayList<Member> list = new ArrayList<Member>();

    public void addMember(Member m) {
        list.add(m);
    }

    public ArrayList<Member> findAll() {
        return list;
    }

    public ArrayList<Member> findByCity(String city) {

        ArrayList<Member> result = new ArrayList<Member>();

        for (Member m : list) {

            if (m.getCity().equalsIgnoreCase(city)) {
                result.add(m);
            }
        }

        return result;
    }
}
